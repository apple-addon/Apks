package com.google.gson.internal.bind;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class SerializationDelegatingTypeAdapter<T> extends com.google.gson.TypeAdapter<T> {
    public SerializationDelegatingTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract com.google.gson.TypeAdapter<T> getSerializationDelegate();
}
