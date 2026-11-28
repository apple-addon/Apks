package com.apple.android.music.profiles;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.profiles.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14042D {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21237p<MediaEntity, C14107o0, Unit> f48874a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21238q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f48875b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21237p<Integer, List<? extends MediaEntity>, Unit> f48876c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21233l<String, Unit> f48877d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC21222a<Unit> f48878e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC21222a<Unit> f48879f;

    /* JADX WARN: Multi-variable type inference failed */
    public C14042D(InterfaceC21237p<? super MediaEntity, ? super C14107o0, Unit> onShelfHeaderClick, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onLockupClicked, InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLockupLongClicked, InterfaceC21233l<? super String, Unit> onEditorialNotesClick, InterfaceC21222a<Unit> onRetry, InterfaceC21222a<Unit> onOptionOverflowClicked) {
        C19981l.m26525g(onShelfHeaderClick, "onShelfHeaderClick");
        C19981l.m26525g(onLockupClicked, "onLockupClicked");
        C19981l.m26525g(onLockupLongClicked, "onLockupLongClicked");
        C19981l.m26525g(onEditorialNotesClick, "onEditorialNotesClick");
        C19981l.m26525g(onRetry, "onRetry");
        C19981l.m26525g(onOptionOverflowClicked, "onOptionOverflowClicked");
        this.f48874a = onShelfHeaderClick;
        this.f48875b = onLockupClicked;
        this.f48876c = onLockupLongClicked;
        this.f48877d = onEditorialNotesClick;
        this.f48878e = onRetry;
        this.f48879f = onOptionOverflowClicked;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14042D)) {
            return false;
        }
        C14042D c14042d = (C14042D) obj;
        return C19981l.m26521c(this.f48874a, c14042d.f48874a) && C19981l.m26521c(this.f48875b, c14042d.f48875b) && C19981l.m26521c(this.f48876c, c14042d.f48876c) && C19981l.m26521c(this.f48877d, c14042d.f48877d) && C19981l.m26521c(this.f48878e, c14042d.f48878e) && C19981l.m26521c(this.f48879f, c14042d.f48879f);
    }

    public final int hashCode() {
        return this.f48879f.hashCode() + ((this.f48878e.hashCode() + ((this.f48877d.hashCode() + ((this.f48876c.hashCode() + ((this.f48875b.hashCode() + (this.f48874a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CuratorLabelScreenActions(onShelfHeaderClick=" + this.f48874a + ", onLockupClicked=" + this.f48875b + ", onLockupLongClicked=" + this.f48876c + ", onEditorialNotesClick=" + this.f48877d + ", onRetry=" + this.f48878e + ", onOptionOverflowClicked=" + this.f48879f + ")";
    }
}
