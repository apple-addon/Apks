package com.apple.android.music.viewmodel;

import android.os.Looper;
import androidx.lifecycle.C;
import androidx.lifecycle.K;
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

    @Override // androidx.lifecycle.H
    public void observe(C c10, final K<? super T> k10) {
        super.observe(c10, new K<T>() { // from class: com.apple.android.music.viewmodel.SingleLiveEventObservable.1
            @Override // androidx.lifecycle.K
            public void onChanged(T t9) {
                if (t9 == SingleLiveEventObservable.this.EMPTY_INSTANCE) {
                    return;
                }
                k10.onChanged(t9);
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

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.H
    public void setValue(T t9) {
        super.setValue(t9);
    }
}
