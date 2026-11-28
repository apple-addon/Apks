package p898ud;

import java.lang.reflect.Type;
import p013Ad.C0127m;
import p013Ad.C0128n;
import p798od.AbstractC21189g;

/* JADX INFO: renamed from: ud.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC23483D {

    /* JADX INFO: renamed from: ud.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC23483D {

        /* JADX INFO: renamed from: a */
        public final C0128n f78474a;

        /* JADX INFO: renamed from: b */
        public final C0127m f78475b;

        public a(C0128n c0128n, C0127m c0127m) {
            this.f78474a = c0128n;
            this.f78475b = c0127m;
        }

        @Override // p898ud.InterfaceC23483D
        /* JADX INFO: renamed from: J */
        public final AbstractC21189g mo29750J(Type type) {
            return this.f78474a.m302b(null, type, this.f78475b);
        }
    }

    /* JADX INFO: renamed from: J */
    AbstractC21189g mo29750J(Type type);
}
