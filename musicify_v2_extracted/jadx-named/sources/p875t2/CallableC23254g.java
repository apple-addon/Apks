package p875t2;

import android.content.Context;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: t2.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC23254g implements Callable<C23258k.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f77577a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f77578b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23253f f77579c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f77580d;

    public CallableC23254g(String str, Context context, C23253f c23253f, int i10) {
        this.f77577a = str;
        this.f77578b = context;
        this.f77579c = c23253f;
        this.f77580d = i10;
    }

    @Override // java.util.concurrent.Callable
    public final C23258k.a call() throws Exception {
        List listOf = List.of(this.f77579c);
        String str = this.f77577a;
        return C23258k.m29554b(this.f77580d, this.f77578b, str, listOf);
    }
}
