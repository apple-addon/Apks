package p898ud;

import java.io.Serializable;
import p674hd.InterfaceC18935e;
import p898ud.InterfaceC23485F;

/* JADX INFO: renamed from: ud.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC23485F<T extends InterfaceC23485F<T>> {

    /* JADX INFO: renamed from: ud.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC23485F<a>, Serializable {

        /* JADX INFO: renamed from: f */
        public static final a f78479f;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a */
        public final InterfaceC18935e.b f78480a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18935e.b f78481b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC18935e.b f78482c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC18935e.b f78483d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC18935e.b f78484e;

        static {
            InterfaceC18935e.b bVar = InterfaceC18935e.b.PUBLIC_ONLY;
            InterfaceC18935e.b bVar2 = InterfaceC18935e.b.ANY;
            f78479f = new a(bVar, bVar, bVar2, bVar2, bVar);
        }

        public a(InterfaceC18935e.b bVar, InterfaceC18935e.b bVar2, InterfaceC18935e.b bVar3, InterfaceC18935e.b bVar4, InterfaceC18935e.b bVar5) {
            this.f78480a = bVar;
            this.f78481b = bVar2;
            this.f78482c = bVar3;
            this.f78483d = bVar4;
            this.f78484e = bVar5;
        }

        public final String toString() {
            return "[Visibility: getter=" + this.f78480a + ",isGetter=" + this.f78481b + ",setter=" + this.f78482c + ",creator=" + this.f78483d + ",field=" + this.f78484e + "]";
        }
    }
}
