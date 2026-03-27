/**
 * Sample React Native App
 * https://github.com/facebook/react-native
 *
 * @format
 */

import { NewAppScreen } from '@react-native/new-app-screen';
import { StatusBar, StyleSheet, useColorScheme, View } from 'react-native';
import {
  SafeAreaProvider,
  useSafeAreaInsets,
} from 'react-native-safe-area-context';

import { NativeModules } from 'react-native';
import { useEffect } from 'react';

function App() {
  const isDarkMode = useColorScheme() === 'dark';
  const { OSWallet } = NativeModules;

  const testWallet = async () => {
    try {
      const docs = await OSWallet.getAllDocuments();
      console.log('Documents:', docs);

      const offer = await OSWallet.resolveOffer('test-offer-uri');
      console.log('Offer:', offer);
    } catch (error) {
      console.error('Wallet error:', error);
    }
  };
  useEffect(() => {
    testWallet();
  }, []);
  return (
    <SafeAreaProvider>
      <StatusBar barStyle={isDarkMode ? 'light-content' : 'dark-content'} />
    </SafeAreaProvider>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
  },
});

export default App;
