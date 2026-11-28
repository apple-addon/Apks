package com.apple.android.music.viewmodel;

import android.os.Looper;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SingleLiveEventObservable<T> extends MutableLiveData<T> {
    protected final T EMPTY_INSTANCE;

    public SingleLiveEventObservable() {
        Type type = ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        if (type instanceof Class) {
            try {
                this.EMPTY_INSTANCE = (T) ((Class) type).newInstance();
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        } else {
            this.EMPTY_INSTANCE = (T) new Object();
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            setValue(this.EMPTY_INSTANCE);
        } else {
            postValue(this.EMPTY_INSTANCE);
        }
    }

    public void call() {
        setValue(null);
    }

    @Override // androidx.lifecycle.AbstractC9138H
    public void observe(InterfaceC9131C interfaceC9131C, final InterfaceC9141K<? super T> interfaceC9141K) {
        super.observe(interfaceC9131C, new InterfaceC9141K<T>() { // from class: com.apple.android.music.viewmodel.SingleLiveEventObservable.1
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(T t9) {
                if (t9 == SingleLiveEventObservable.this.EMPTY_INSTANCE) {
                    return;
                }
                interfaceC9141K.onChanged(t9);
                SingleLiveEventObservable singleLiveEventObservable = SingleLiveEventObservable.this;
                singleLiveEventObservable.postValue(singleLiveEventObservable.EMPTY_INSTANCE);
            }
        });
    }

    public void postEvent(T t9) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            setValue(t9);
        } else {
            postValue(t9);
        }
    }

    public void postFromBackgroundEvent(T t9) {
        postValue(t9);
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.AbstractC9138H
    public void setValue(T t9) {
        super.setValue(t9);
    }
}
