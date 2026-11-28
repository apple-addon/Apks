package p089E1;

import java.text.BreakIterator;
import kotlin.jvm.internal.C19965G;

/* JADX INFO: renamed from: E1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0966a implements InterfaceC0975j {
    @Override // p089E1.InterfaceC0975j
    /* JADX INFO: renamed from: a */
    public final void mo1659a(C0978m c0978m) {
        if (c0978m.m1691e()) {
            c0978m.m1687a(c0978m.f3145d, c0978m.f3146e);
            return;
        }
        if (c0978m.m1690d() == -1) {
            int i10 = c0978m.f3143b;
            int i11 = c0978m.f3144c;
            c0978m.m1694h(i10, i10);
            c0978m.m1687a(i10, i11);
            return;
        }
        if (c0978m.m1690d() == 0) {
            return;
        }
        String string = c0978m.f3142a.toString();
        int iM1690d = c0978m.m1690d();
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(string);
        c0978m.m1687a(characterInstance.preceding(iM1690d), c0978m.m1690d());
    }

    public final boolean equals(Object obj) {
        return obj instanceof C0966a;
    }

    public final int hashCode() {
        return C19965G.f64588a.mo26494b(C0966a.class).hashCode();
    }

    public final String toString() {
        return "BackspaceCommand()";
    }
}
