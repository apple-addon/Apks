package p875t2;

import android.content.Context;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: t2.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC23256i implements Callable<C23258k.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f77582a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f77583b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f77584c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f77585d;

    public CallableC23256i(int i10, Context context, String str, List list) {
        this.f77582a = str;
        this.f77583b = context;
        this.f77584c = list;
        this.f77585d = i10;
    }

    @Override // java.util.concurrent.Callable
    public final C23258k.a call() throws Exception {
        try {
            String str = this.f77582a;
            return C23258k.m29554b(this.f77585d, this.f77583b, str, this.f77584c);
        } catch (Throwable unused) {
            return new C23258k.a(-3);
        }
    }
}
