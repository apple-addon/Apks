package p229Kg;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2401f;
import p187Ig.InterfaceC2402g;
import p208Jg.InterfaceC2920b;

/* JADX INFO: renamed from: Kg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3317d implements InterfaceC2920b<C3317d> {

    /* JADX INFO: renamed from: e */
    public static final C3314a f11135e = new C3314a();

    /* JADX INFO: renamed from: f */
    public static final C3315b f11136f = new C3315b();

    /* JADX INFO: renamed from: g */
    public static final C3316c f11137g = new C3316c();

    /* JADX INFO: renamed from: h */
    public static final a f11138h = new a();

    /* JADX INFO: renamed from: a */
    public final HashMap f11139a;

    /* JADX INFO: renamed from: b */
    public final HashMap f11140b;

    /* JADX INFO: renamed from: c */
    public final C3314a f11141c;

    /* JADX INFO: renamed from: d */
    public boolean f11142d;

    /* JADX INFO: renamed from: Kg.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC2401f<Date> {

        /* JADX INFO: renamed from: a */
        public static final SimpleDateFormat f11143a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f11143a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        @Override // p187Ig.InterfaceC2396a
        public final void encode(Object obj, InterfaceC2402g interfaceC2402g) throws IOException {
            interfaceC2402g.mo3777f(f11143a.format((Date) obj));
        }
    }

    public C3317d() {
        HashMap map = new HashMap();
        this.f11139a = map;
        HashMap map2 = new HashMap();
        this.f11140b = map2;
        this.f11141c = f11135e;
        this.f11142d = false;
        map2.put(String.class, f11136f);
        map.remove(String.class);
        map2.put(Boolean.class, f11137g);
        map.remove(Boolean.class);
        map2.put(Date.class, f11138h);
        map.remove(Date.class);
    }

    @Override // p208Jg.InterfaceC2920b
    /* JADX INFO: renamed from: a */
    public final InterfaceC2920b mo4746a(Class cls, InterfaceC2399d interfaceC2399d) {
        this.f11139a.put(cls, interfaceC2399d);
        this.f11140b.remove(cls);
        return this;
    }
}
