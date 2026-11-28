package Xg;

import J4.Y;
import android.content.Context;
import p326pg.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        String e(Context context);
    }

    public static p326pg.a<?> a(String str, String str2) {
        Xg.a aVar = new Xg.a(str, str2);
        p326pg.a.C0805a c0805aA = p326pg.a.a(d.class);
        c0805aA.f68566e = 1;
        c0805aA.f68567f = new Y(aVar, 9);
        return c0805aA.b();
    }

    public static p326pg.a<?> b(String str, a<Context> aVar) {
        p326pg.a.C0805a c0805aA = p326pg.a.a(d.class);
        c0805aA.f68566e = 1;
        c0805aA.a(k.a(Context.class));
        c0805aA.f68567f = new e(str, aVar);
        return c0805aA.b();
    }
}
