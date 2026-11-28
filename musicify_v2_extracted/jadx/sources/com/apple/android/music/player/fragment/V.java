package com.apple.android.music.player.fragment;

import J4.C1483x;
import J4.r4;
import android.os.Bundle;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.playback.MediaSessionConstants;
import p202ja.C5143u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V implements VocalAttenuationControl.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46721a;

    public V(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46721a = playerLyricsViewFragment;
    }

    public final void a(VocalAttenuationControl.d dVar) {
        if (dVar != VocalAttenuationControl.d.DRAGGING) {
            this.f46721a.a2();
        }
    }

    public final void b(VocalAttenuationControl.d dVar, VocalAttenuationControl.d dVar2) {
        float fFloatValue;
        this.f46721a.O1();
        if (dVar != VocalAttenuationControl.d.ON || dVar2 != VocalAttenuationControl.d.OFF) {
            if (dVar == VocalAttenuationControl.d.OFF) {
                Boolean bool = Boolean.FALSE;
                C5143u0.f60957B = bool;
                C5143u0.f60961a.getClass();
                C5143u0.j().h(C5143u0.f60977r, bool);
                com.apple.android.music.player.L0 l10 = com.apple.android.music.player.L0.f45981a;
                Bundle bundleB = F9.f.b(0, MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_MODE);
                r4 r4Var = new r4(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION, bundleB);
                C1483x c1483x = p182ia.a.f59746f;
                if (c1483x != null) {
                    kotlin.jvm.internal.l.d(c1483x.q0(r4Var, bundleB));
                    return;
                }
                return;
            }
            return;
        }
        Boolean bool2 = Boolean.TRUE;
        C5143u0.f60957B = bool2;
        C5143u0 c5143u0 = C5143u0.f60961a;
        c5143u0.getClass();
        C5143u0.j().h(C5143u0.f60977r, bool2);
        com.apple.android.music.player.L0 l11 = com.apple.android.music.player.L0.f45981a;
        Bundle bundleB2 = F9.f.b(1, MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_MODE);
        r4 r4Var2 = new r4(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION, bundleB2);
        C1483x c1483x2 = p182ia.a.f59746f;
        if (c1483x2 != null) {
            kotlin.jvm.internal.l.d(c1483x2.q0(r4Var2, bundleB2));
        }
        Float f10 = C5143u0.f60958C;
        if (f10 != null) {
            fFloatValue = f10.floatValue();
        } else {
            synchronized (c5143u0) {
                Float f11 = C5143u0.f60958C;
                if (f11 != null) {
                    fFloatValue = f11.floatValue();
                } else {
                    fFloatValue = ((Number) C5143u0.j().d(C5143u0.f60978s, Float.valueOf(0.1f))).floatValue();
                    C5143u0.f60958C = Float.valueOf(fFloatValue);
                }
            }
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, fFloatValue));
        Bundle bundle = new Bundle();
        bundle.putFloat(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_LEVEL, fMax);
        r4 r4Var3 = new r4(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL, bundle);
        C1483x c1483x3 = p182ia.a.f59746f;
        if (c1483x3 != null) {
            kotlin.jvm.internal.l.d(c1483x3.q0(r4Var3, bundle));
        }
        String str = PlayerLyricsViewFragment.f46527o1;
    }
}
