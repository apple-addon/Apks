package p392t2;

import android.content.Context;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Callable<k.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f75840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f75841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f75842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75843d;

    public g(String str, Context context, f fVar, int i10) {
        this.f75840a = str;
        this.f75841b = context;
        this.f75842c = fVar;
        this.f75843d = i10;
    }

    @Override // java.util.concurrent.Callable
    public final k.a call() throws Exception {
        List listOf = List.of(this.f75842c);
        String str = this.f75840a;
        return k.b(this.f75843d, this.f75841b, str, listOf);
    }
}
