package com.apple.android.music.player.fragment;

import android.os.Bundle;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.C13606L0;
import kotlin.jvm.internal.C19981l;
import p118F9.C1360f;
import p196J4.C2775r4;
import p196J4.C2806x;
import p692ia.C19132a;
import p712ja.C19465u0;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13761V implements VocalAttenuationControl.InterfaceC12107b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47993a;

    public C13761V(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47993a = playerLyricsViewFragment;
    }

    /* JADX INFO: renamed from: a */
    public final void m17430a(VocalAttenuationControl.EnumC12109d enumC12109d) {
        if (enumC12109d != VocalAttenuationControl.EnumC12109d.DRAGGING) {
            this.f47993a.mo17336a2();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m17431b(VocalAttenuationControl.EnumC12109d enumC12109d, VocalAttenuationControl.EnumC12109d enumC12109d2) {
        float fFloatValue;
        this.f47993a.m17433O1();
        if (enumC12109d != VocalAttenuationControl.EnumC12109d.f43717ON || enumC12109d2 != VocalAttenuationControl.EnumC12109d.OFF) {
            if (enumC12109d == VocalAttenuationControl.EnumC12109d.OFF) {
                Boolean bool = Boolean.FALSE;
                C19465u0.f62543B = bool;
                C19465u0.f62547a.getClass();
                C19465u0.m25828j().m25683h(C19465u0.f62564r, bool);
                C13606L0 c13606l0 = C13606L0.f47246a;
                Bundle bundleM2287b = C1360f.m2287b(0, MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_MODE);
                C2775r4 c2775r4 = new C2775r4(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION, bundleM2287b);
                C2806x c2806x = C19132a.f61314f;
                if (c2806x != null) {
                    C19981l.m26522d(c2806x.m4128q0(c2775r4, bundleM2287b));
                    return;
                }
                return;
            }
            return;
        }
        Boolean bool2 = Boolean.TRUE;
        C19465u0.f62543B = bool2;
        C19465u0 c19465u0 = C19465u0.f62547a;
        c19465u0.getClass();
        C19465u0.m25828j().m25683h(C19465u0.f62564r, bool2);
        C13606L0 c13606l1 = C13606L0.f47246a;
        Bundle bundleM2287b2 = C1360f.m2287b(1, MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_MODE);
        C2775r4 c2775r5 = new C2775r4(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION, bundleM2287b2);
        C2806x c2806x2 = C19132a.f61314f;
        if (c2806x2 != null) {
            C19981l.m26522d(c2806x2.m4128q0(c2775r5, bundleM2287b2));
        }
        Float f10 = C19465u0.f62544C;
        if (f10 != null) {
            fFloatValue = f10.floatValue();
        } else {
            synchronized (c19465u0) {
                Float f11 = C19465u0.f62544C;
                if (f11 != null) {
                    fFloatValue = f11.floatValue();
                } else {
                    fFloatValue = ((Number) C19465u0.m25828j().m25679d(C19465u0.f62565s, Float.valueOf(0.1f))).floatValue();
                    C19465u0.f62544C = Float.valueOf(fFloatValue);
                }
            }
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, fFloatValue));
        Bundle bundle = new Bundle();
        bundle.putFloat(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_LEVEL, fMax);
        C2775r4 c2775r6 = new C2775r4(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL, bundle);
        C2806x c2806x3 = C19132a.f61314f;
        if (c2806x3 != null) {
            C19981l.m26522d(c2806x3.m4128q0(c2775r6, bundle));
        }
        String str = PlayerLyricsViewFragment.f47798o1;
    }
}
