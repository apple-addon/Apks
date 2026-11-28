package com.apple.android.music.collection.mediaapi.fragment;

import android.content.res.Resources;
import com.apple.android.music.R;
import kotlin.Unit;
import p446w0.S5;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3299l1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f39217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39218b;

    public C3299l1(PlaylistEditFragment playlistEditFragment, InterfaceC7000t0 interfaceC7000t0) {
        this.f39217a = playlistEditFragment;
        this.f39218b = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            interfaceC6988n2.P(-1070591440);
            Object objA = interfaceC6988n2.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new Ck.J(5);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarB = p447w1.v.b(aVar, false, (p308oi.l) objA);
            Resources resources = this.f39217a.getResources();
            InterfaceC7000t0 interfaceC7000t0 = this.f39218b;
            String quantityString = resources.getQuantityString(R.plurals.playlist_selected_song_feedback, ((Number) interfaceC7000t0.getValue()).intValue(), interfaceC7000t0.getValue());
            kotlin.jvm.internal.l.f(quantityString, "getQuantityString(...)");
            S5.b(quantityString, iVarB, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 0, 0, 262136);
        }
        return Unit.f62964a;
    }
}
