package B7;

import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Aa.f f927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.collection2.fragment.c f928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.a<Unit> f929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.a<Unit> f930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.a<Unit> f931e;

    public c(Aa.f fVar, com.apple.android.music.collection2.fragment.c cVar, p308oi.a onPlayClick, p308oi.a onShuffleClick, p308oi.a onActionButtonClick) {
        l.g(onPlayClick, "onPlayClick");
        l.g(onShuffleClick, "onShuffleClick");
        l.g(onActionButtonClick, "onActionButtonClick");
        this.f927a = fVar;
        this.f928b = cVar;
        this.f929c = onPlayClick;
        this.f930d = onShuffleClick;
        this.f931e = onActionButtonClick;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f927a.equals(cVar.f927a) && this.f928b.equals(cVar.f928b) && l.c(this.f929c, cVar.f929c) && l.c(this.f930d, cVar.f930d) && l.c(this.f931e, cVar.f931e);
    }

    public final int hashCode() {
        return this.f931e.hashCode() + ((this.f930d.hashCode() + ((this.f929c.hashCode() + ((this.f928b.hashCode() + (this.f927a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CollectionHeaderCallbacks(onSubtitleClick=" + this.f927a + ", onNotesClick=" + this.f928b + ", onPlayClick=" + this.f929c + ", onShuffleClick=" + this.f930d + ", onActionButtonClick=" + this.f931e + ")";
    }
}
