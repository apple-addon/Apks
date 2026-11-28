package Hd;

import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lg.h f6289a;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Lg.g gVar = Lg.h.a.f11752d;
        map.put(r.class, g.f6240a);
        map2.remove(r.class);
        map.put(Kd.a.class, c.f6227a);
        map2.remove(Kd.a.class);
        map.put(Kd.f.class, i.f6245a);
        map2.remove(Kd.f.class);
        map.put(Kd.d.class, f.f6237a);
        map2.remove(Kd.d.class);
        map.put(Kd.c.class, e.f6234a);
        map2.remove(Kd.c.class);
        map.put(Kd.b.class, d.f6232a);
        map2.remove(Kd.b.class);
        map.put(Kd.e.class, h.f6242a);
        map2.remove(Kd.e.class);
        f6289a = new Lg.h(new HashMap(map), new HashMap(map2), gVar);
    }

    public abstract Kd.a a();
}
