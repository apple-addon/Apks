package p029B7;

import com.apple.android.music.collection2.fragment.C11193c;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0100f;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: B7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0258c {

    /* JADX INFO: renamed from: a */
    public final C0100f f909a;

    /* JADX INFO: renamed from: b */
    public final C11193c f910b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21222a<Unit> f911c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21222a<Unit> f912d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC21222a<Unit> f913e;

    public C0258c(C0100f c0100f, C11193c c11193c, InterfaceC21222a onPlayClick, InterfaceC21222a onShuffleClick, InterfaceC21222a onActionButtonClick) {
        C19981l.m26525g(onPlayClick, "onPlayClick");
        C19981l.m26525g(onShuffleClick, "onShuffleClick");
        C19981l.m26525g(onActionButtonClick, "onActionButtonClick");
        this.f909a = c0100f;
        this.f910b = c11193c;
        this.f911c = onPlayClick;
        this.f912d = onShuffleClick;
        this.f913e = onActionButtonClick;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0258c)) {
            return false;
        }
        C0258c c0258c = (C0258c) obj;
        return this.f909a.equals(c0258c.f909a) && this.f910b.equals(c0258c.f910b) && C19981l.m26521c(this.f911c, c0258c.f911c) && C19981l.m26521c(this.f912d, c0258c.f912d) && C19981l.m26521c(this.f913e, c0258c.f913e);
    }

    public final int hashCode() {
        return this.f913e.hashCode() + ((this.f912d.hashCode() + ((this.f911c.hashCode() + ((this.f910b.hashCode() + (this.f909a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CollectionHeaderCallbacks(onSubtitleClick=" + this.f909a + ", onNotesClick=" + this.f910b + ", onPlayClick=" + this.f911c + ", onShuffleClick=" + this.f912d + ", onActionButtonClick=" + this.f913e + ")";
    }
}
