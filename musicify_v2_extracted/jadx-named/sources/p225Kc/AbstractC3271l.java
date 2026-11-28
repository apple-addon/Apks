package p225Kc;

import p183Ic.EnumC2356a;
import p183Ic.EnumC2358c;

/* JADX INFO: renamed from: Kc.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3271l {

    /* JADX INFO: renamed from: a */
    public static final b f10970a;

    /* JADX INFO: renamed from: b */
    public static final c f10971b;

    /* JADX INFO: renamed from: c */
    public static final e f10972c;

    /* JADX INFO: renamed from: Kc.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC3271l {
        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: a */
        public final boolean mo5142a() {
            return true;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: b */
        public final boolean mo5143b() {
            return true;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: c */
        public final boolean mo5144c(EnumC2356a enumC2356a) {
            return enumC2356a == EnumC2356a.REMOTE;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: d */
        public final boolean mo5145d(boolean z10, EnumC2356a enumC2356a, EnumC2358c enumC2358c) {
            return (enumC2356a == EnumC2356a.RESOURCE_DISK_CACHE || enumC2356a == EnumC2356a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: renamed from: Kc.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends AbstractC3271l {
        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: a */
        public final boolean mo5142a() {
            return false;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: b */
        public final boolean mo5143b() {
            return false;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: c */
        public final boolean mo5144c(EnumC2356a enumC2356a) {
            return false;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: d */
        public final boolean mo5145d(boolean z10, EnumC2356a enumC2356a, EnumC2358c enumC2358c) {
            return false;
        }
    }

    /* JADX INFO: renamed from: Kc.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AbstractC3271l {
        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: a */
        public final boolean mo5142a() {
            return true;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: b */
        public final boolean mo5143b() {
            return false;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: c */
        public final boolean mo5144c(EnumC2356a enumC2356a) {
            return (enumC2356a == EnumC2356a.DATA_DISK_CACHE || enumC2356a == EnumC2356a.MEMORY_CACHE) ? false : true;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: d */
        public final boolean mo5145d(boolean z10, EnumC2356a enumC2356a, EnumC2358c enumC2358c) {
            return false;
        }
    }

    /* JADX INFO: renamed from: Kc.l$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends AbstractC3271l {
        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: a */
        public final boolean mo5142a() {
            return false;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: b */
        public final boolean mo5143b() {
            return true;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: c */
        public final boolean mo5144c(EnumC2356a enumC2356a) {
            return false;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: d */
        public final boolean mo5145d(boolean z10, EnumC2356a enumC2356a, EnumC2358c enumC2358c) {
            return (enumC2356a == EnumC2356a.RESOURCE_DISK_CACHE || enumC2356a == EnumC2356a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: renamed from: Kc.l$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e extends AbstractC3271l {
        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: a */
        public final boolean mo5142a() {
            return true;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: b */
        public final boolean mo5143b() {
            return true;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: c */
        public final boolean mo5144c(EnumC2356a enumC2356a) {
            return enumC2356a == EnumC2356a.REMOTE;
        }

        @Override // p225Kc.AbstractC3271l
        /* JADX INFO: renamed from: d */
        public final boolean mo5145d(boolean z10, EnumC2356a enumC2356a, EnumC2358c enumC2358c) {
            return ((z10 && enumC2356a == EnumC2356a.DATA_DISK_CACHE) || enumC2356a == EnumC2356a.LOCAL) && enumC2358c == EnumC2358c.TRANSFORMED;
        }
    }

    static {
        new a();
        f10970a = new b();
        f10971b = new c();
        new d();
        f10972c = new e();
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo5142a();

    /* JADX INFO: renamed from: b */
    public abstract boolean mo5143b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo5144c(EnumC2356a enumC2356a);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo5145d(boolean z10, EnumC2356a enumC2356a, EnumC2358c enumC2358c);
}
