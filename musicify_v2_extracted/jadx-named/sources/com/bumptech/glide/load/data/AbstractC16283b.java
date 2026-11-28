package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.EnumC16271g;
import java.io.IOException;
import p183Ic.EnumC2356a;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC16283b<T> implements InterfaceC16285d<T> {

    /* JADX INFO: renamed from: a */
    public final String f53843a;

    /* JADX INFO: renamed from: b */
    public final AssetManager f53844b;

    /* JADX INFO: renamed from: c */
    public T f53845c;

    public AbstractC16283b(AssetManager assetManager, String str) {
        this.f53844b = assetManager;
        this.f53843a = str;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: b */
    public final void mo3228b() {
        T t9 = this.f53845c;
        if (t9 == null) {
            return;
        }
        try {
            mo20123c(t9);
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo20123c(T t9) throws IOException;

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: d */
    public final EnumC2356a mo3229d() {
        return EnumC2356a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: e */
    public final void mo3230e(EnumC16271g enumC16271g, InterfaceC16285d.a<? super T> aVar) {
        try {
            T tMo20124f = mo20124f(this.f53844b, this.f53843a);
            this.f53845c = tMo20124f;
            aVar.mo5121f(tMo20124f);
        } catch (IOException e10) {
            Log.isLoggable("AssetPathFetcher", 3);
            aVar.mo5120c(e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract T mo20124f(AssetManager assetManager, String str) throws IOException;

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    public final void cancel() {
    }
}
