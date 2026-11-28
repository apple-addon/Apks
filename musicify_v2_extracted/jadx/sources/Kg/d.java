package Kg;

import Ig.g;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Jg.b<d> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Kg.a f11010e = new Kg.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f11011f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f11012g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f11013h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f11014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f11015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Kg.a f11016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11017d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Ig.f<Date> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SimpleDateFormat f11018a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f11018a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        @Override // Ig.a
        public final void encode(Object obj, g gVar) throws IOException {
            gVar.f(f11018a.format((Date) obj));
        }
    }

    public d() {
        HashMap map = new HashMap();
        this.f11014a = map;
        HashMap map2 = new HashMap();
        this.f11015b = map2;
        this.f11016c = f11010e;
        this.f11017d = false;
        map2.put(String.class, f11011f);
        map.remove(String.class);
        map2.put(Boolean.class, f11012g);
        map.remove(Boolean.class);
        map2.put(Date.class, f11013h);
        map.remove(Date.class);
    }

    @Override // Jg.b
    public final Jg.b a(Class cls, Ig.d dVar) {
        this.f11014a.put(cls, dVar);
        this.f11015b.remove(cls);
        return this;
    }
}
