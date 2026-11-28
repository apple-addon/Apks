package p422ud;

import java.io.Serializable;
import p164hd.InterfaceC5011e;
import p422ud.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface F<T extends F<T>> {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements F<a>, Serializable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f76728f;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC5011e.b f76729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC5011e.b f76730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final InterfaceC5011e.b f76731c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final InterfaceC5011e.b f76732d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final InterfaceC5011e.b f76733e;

        static {
            InterfaceC5011e.b bVar = InterfaceC5011e.b.PUBLIC_ONLY;
            InterfaceC5011e.b bVar2 = InterfaceC5011e.b.ANY;
            f76728f = new a(bVar, bVar, bVar2, bVar2, bVar);
        }

        public a(InterfaceC5011e.b bVar, InterfaceC5011e.b bVar2, InterfaceC5011e.b bVar3, InterfaceC5011e.b bVar4, InterfaceC5011e.b bVar5) {
            this.f76729a = bVar;
            this.f76730b = bVar2;
            this.f76731c = bVar3;
            this.f76732d = bVar4;
            this.f76733e = bVar5;
        }

        public final String toString() {
            return "[Visibility: getter=" + this.f76729a + ",isGetter=" + this.f76730b + ",setter=" + this.f76731c + ",creator=" + this.f76732d + ",field=" + this.f76733e + "]";
        }
    }
}
