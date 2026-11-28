package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.EnumC16271g;
import java.io.FileNotFoundException;
import java.io.IOException;
import p183Ic.EnumC2356a;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC16293l<T> implements InterfaceC16285d<T> {

    /* JADX INFO: renamed from: a */
    public final Uri f53864a;

    /* JADX INFO: renamed from: b */
    public final ContentResolver f53865b;

    /* JADX INFO: renamed from: c */
    public T f53866c;

    public AbstractC16293l(ContentResolver contentResolver, Uri uri) {
        this.f53865b = contentResolver;
        this.f53864a = uri;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: b */
    public final void mo3228b() {
        T t9 = this.f53866c;
        if (t9 != null) {
            try {
                mo20121c(t9);
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo20121c(T t9) throws IOException;

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: d */
    public final EnumC2356a mo3229d() {
        return EnumC2356a.LOCAL;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Object] */
    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: e */
    public final void mo3230e(EnumC16271g enumC16271g, InterfaceC16285d.a<? super T> aVar) {
        try {
            ?? r10 = (T) mo20122f(this.f53865b, this.f53864a);
            this.f53866c = r10;
            aVar.mo5121f(r10);
        } catch (FileNotFoundException e10) {
            Log.isLoggable("LocalUriFetcher", 3);
            aVar.mo5120c(e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract Object mo20122f(ContentResolver contentResolver, Uri uri) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    public final void cancel() {
    }
}
