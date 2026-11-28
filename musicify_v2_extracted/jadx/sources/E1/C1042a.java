package E1;

import java.text.BreakIterator;

/* JADX INFO: renamed from: E1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1042a implements InterfaceC1051j {
    @Override // E1.InterfaceC1051j
    public final void a(C1054m c1054m) {
        if (c1054m.e()) {
            c1054m.a(c1054m.f3140d, c1054m.f3141e);
            return;
        }
        if (c1054m.d() == -1) {
            int i10 = c1054m.f3138b;
            int i11 = c1054m.f3139c;
            c1054m.h(i10, i10);
            c1054m.a(i10, i11);
            return;
        }
        if (c1054m.d() == 0) {
            return;
        }
        String string = c1054m.f3137a.toString();
        int iD = c1054m.d();
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(string);
        c1054m.a(characterInstance.preceding(iD), c1054m.d());
    }

    public final boolean equals(Object obj) {
        return obj instanceof C1042a;
    }

    public final int hashCode() {
        return kotlin.jvm.internal.G.f62970a.b(C1042a.class).hashCode();
    }

    public final String toString() {
        return "BackspaceCommand()";
    }
}
