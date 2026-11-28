package com.apple.android.music.profiles;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.p<MediaEntity, o0, Unit> f47587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f47588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.p<Integer, List<? extends MediaEntity>, Unit> f47589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.l<String, Unit> f47590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.a<Unit> f47591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.a<Unit> f47592f;

    /* JADX WARN: Multi-variable type inference failed */
    public D(p308oi.p<? super MediaEntity, ? super o0, Unit> onShelfHeaderClick, p308oi.q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onLockupClicked, p308oi.p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLockupLongClicked, p308oi.l<? super String, Unit> onEditorialNotesClick, p308oi.a<Unit> onRetry, p308oi.a<Unit> onOptionOverflowClicked) {
        kotlin.jvm.internal.l.g(onShelfHeaderClick, "onShelfHeaderClick");
        kotlin.jvm.internal.l.g(onLockupClicked, "onLockupClicked");
        kotlin.jvm.internal.l.g(onLockupLongClicked, "onLockupLongClicked");
        kotlin.jvm.internal.l.g(onEditorialNotesClick, "onEditorialNotesClick");
        kotlin.jvm.internal.l.g(onRetry, "onRetry");
        kotlin.jvm.internal.l.g(onOptionOverflowClicked, "onOptionOverflowClicked");
        this.f47587a = onShelfHeaderClick;
        this.f47588b = onLockupClicked;
        this.f47589c = onLockupLongClicked;
        this.f47590d = onEditorialNotesClick;
        this.f47591e = onRetry;
        this.f47592f = onOptionOverflowClicked;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d10 = (D) obj;
        return kotlin.jvm.internal.l.c(this.f47587a, d10.f47587a) && kotlin.jvm.internal.l.c(this.f47588b, d10.f47588b) && kotlin.jvm.internal.l.c(this.f47589c, d10.f47589c) && kotlin.jvm.internal.l.c(this.f47590d, d10.f47590d) && kotlin.jvm.internal.l.c(this.f47591e, d10.f47591e) && kotlin.jvm.internal.l.c(this.f47592f, d10.f47592f);
    }

    public final int hashCode() {
        return this.f47592f.hashCode() + ((this.f47591e.hashCode() + ((this.f47590d.hashCode() + ((this.f47589c.hashCode() + ((this.f47588b.hashCode() + (this.f47587a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CuratorLabelScreenActions(onShelfHeaderClick=" + this.f47587a + ", onLockupClicked=" + this.f47588b + ", onLockupLongClicked=" + this.f47589c + ", onEditorialNotesClick=" + this.f47590d + ", onRetry=" + this.f47591e + ", onOptionOverflowClicked=" + this.f47592f + ")";
    }
}
