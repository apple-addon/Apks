package p392t2;

import android.content.Context;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Callable<k.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f75845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f75846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f75847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75848d;

    public i(int i10, Context context, String str, List list) {
        this.f75845a = str;
        this.f75846b = context;
        this.f75847c = list;
        this.f75848d = i10;
    }

    @Override // java.util.concurrent.Callable
    public final k.a call() throws Exception {
        try {
            String str = this.f75845a;
            return k.b(this.f75848d, this.f75846b, str, this.f75847c);
        } catch (Throwable unused) {
            return new k.a(-3);
        }
    }
}
