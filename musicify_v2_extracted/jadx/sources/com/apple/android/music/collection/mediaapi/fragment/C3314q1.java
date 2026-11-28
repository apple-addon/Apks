package com.apple.android.music.collection.mediaapi.fragment;

import Nj.C1699g;
import android.view.View;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.model.CollectionItemView;
import java.util.HashMap;
import kotlin.Unit;
import p312p1.InterfaceC5645a1;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3314q1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f39270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f39271e;

    public /* synthetic */ C3314q1(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f39267a = i10;
        this.f39268b = obj;
        this.f39269c = obj2;
        this.f39270d = obj3;
        this.f39271e = obj4;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f39271e;
        Object obj2 = this.f39270d;
        Object obj3 = this.f39269c;
        Object obj4 = this.f39268b;
        switch (this.f39267a) {
            case 0:
                InterfaceC5645a1 interfaceC5645a1 = (InterfaceC5645a1) obj4;
                if (interfaceC5645a1 != null) {
                    interfaceC5645a1.b();
                }
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj3;
                playlistEditFragment.D1();
                Nj.G g10 = (Nj.G) obj2;
                C1699g.c(g10, null, null, new B1((p308oi.l) obj, C1699g.c(g10, null, null, new C1(playlistEditFragment, null), 3), playlistEditFragment, null), 3);
                PlaylistEditFragment.C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, null, "Next", null, null, 492);
                break;
            default:
                ((p308oi.a) obj4).invoke();
                C3492t0 c3492t0 = (C3492t0) obj3;
                if (c3492t0 != null) {
                    c3492t0.a0((CollectionItemView) obj2, (View) obj, 0, null);
                }
                break;
        }
        return Unit.f62964a;
    }
}
