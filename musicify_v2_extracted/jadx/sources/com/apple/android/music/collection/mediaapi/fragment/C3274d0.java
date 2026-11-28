package com.apple.android.music.collection.mediaapi.fragment;

import Sa.EnumC2148w;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3274d0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f39106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f39107d;

    public /* synthetic */ C3274d0(int i10, Serializable serializable, Object obj, Object obj2) {
        this.f39104a = i10;
        this.f39105b = obj;
        this.f39106c = serializable;
        this.f39107d = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10;
        Serializable serializable = this.f39106c;
        Object obj2 = this.f39105b;
        Object obj3 = this.f39107d;
        switch (this.f39104a) {
            case 0:
                p252m1.A coordinates = (p252m1.A) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                kotlin.jvm.internal.l.g(coordinates, "coordinates");
                float fQ1 = ((O1.c) obj2).q1((int) (coordinates.a() >> 32));
                if (O1.f.a(fQ1, 0) > 0) {
                    ((kotlin.jvm.internal.C) serializable).f62966a = (fQ1 - ((PlaylistEditCoverFragment) obj3).f38844c) / 2;
                }
                return Unit.f62964a;
            default:
                Serializable it = (Serializable) obj;
                kotlin.jvm.internal.l.g(it, "it");
                String str = it instanceof String ? (String) it : null;
                if (str == null) {
                    return Unit.f62964a;
                }
                int iY = p042bi.n.Y((String[]) obj3, str);
                int i11 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj2;
                internalDebugSettingsFragment.getClass();
                int i12 = InternalDebugSettingsFragment.e.f49416b[((EnumC2148w) serializable).ordinal()];
                if (i12 == 1) {
                    p202ja.B b10 = p202ja.B.f60375a;
                    p202ja.B.b().h(p202ja.B.f60378d, str);
                } else if (i12 == 2) {
                    MediaPlaybackPreferences.FlavorSelection[] flavorSelectionArrValues = MediaPlaybackPreferences.FlavorSelection.values();
                    if (iY >= 0 && (i10 = iY + 1) < flavorSelectionArrValues.length) {
                        MediaPlaybackPreferences.FlavorSelection flavorSelection = flavorSelectionArrValues[i10];
                        InternalDebugSettingsFragment.u1().settFlavorModeSelected(flavorSelection);
                        internalDebugSettingsFragment.f49388b.setValue(flavorSelection);
                    }
                } else if (i12 == 3) {
                    p202ja.B b11 = p202ja.B.f60375a;
                    p202ja.B.b().h(p202ja.B.f60392s, str);
                } else if (i12 == 4) {
                    p202ja.B b12 = p202ja.B.f60375a;
                    p202ja.B.b().h(p202ja.B.f60394u, str);
                } else {
                    if (i12 != 5) {
                        throw new p020ai.n();
                    }
                    p202ja.B b13 = p202ja.B.f60375a;
                    p202ja.B.b().h(p202ja.B.f60380f, str);
                }
                internalDebugSettingsFragment.v1().dismissSelectionDialog();
                return Unit.f62964a;
        }
    }
}
