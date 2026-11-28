package Sb;

import com.apple.android.music.collection.mediaapi.fragment.C3290i1;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.ui.modal.EnumC4126u0;
import java.util.List;
import kotlin.Unit;
import p242la.C5328d;
import p506z0.C6993p0;
import p506z0.C6994q;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class X implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19933c;

    public /* synthetic */ X(Object obj, int i10, Object obj2) {
        this.f19931a = i10;
        this.f19932b = obj;
        this.f19933c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19931a) {
            case 0:
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) this.f19933c;
                interfaceC7000t0.setValue(Boolean.valueOf(!((Boolean) interfaceC7000t0.getValue()).booleanValue()));
                Boolean bool = (Boolean) interfaceC7000t0.getValue();
                bool.getClass();
                ((p308oi.l) this.f19932b).invoke(bool);
                return Unit.f62964a;
            case 1:
                int i10 = C3290i1.a.f39187a[((EnumC4126u0) ((com.apple.android.music.ui.modal.Y0) this.f19932b).f50829a.f83967a.f84073h.getValue()).ordinal()];
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) this.f19933c;
                if (i10 == 1) {
                    com.apple.android.music.metrics.c.i(playlistEditFragment, PlaylistEditFragment.f38861e);
                } else if (i10 == 2) {
                    com.apple.android.music.metrics.c.i(playlistEditFragment, PlaylistEditFragment.f38862f);
                } else if (i10 != 3) {
                    throw new p020ai.n();
                }
                return Unit.f62964a;
            case 2:
                ((C5328d) this.f19932b).f63897f.invoke((MediaEntity) this.f19933c);
                return Unit.f62964a;
            case 3:
                ((p242la.M1) this.f19932b).f63647d.invoke(0, (List) this.f19933c, ClickEvent.ClickTargetType.shelfItem);
                return Unit.f62964a;
            default:
                C6993p0 c6993p0 = (C6993p0) this.f19933c;
                ((C6994q) this.f19932b).j0(c6993p0.f86111a, c6993p0.f86117g, c6993p0.f86112b);
                return Unit.f62964a;
        }
    }
}
