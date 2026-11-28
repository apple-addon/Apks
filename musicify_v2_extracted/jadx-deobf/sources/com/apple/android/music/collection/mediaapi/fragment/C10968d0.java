package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8537n;
import bi.C10075n;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19961C;
import kotlin.jvm.internal.C19981l;
import p295O1.C4292f;
import p295O1.InterfaceC4289c;
import p388Sa.EnumC5818w;
import p712ja.C19367B;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10968d0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40280a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40281b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Serializable f40282c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f40283d;

    public /* synthetic */ C10968d0(int i10, Serializable serializable, Object obj, Object obj2) {
        this.f40280a = i10;
        this.f40281b = obj;
        this.f40282c = serializable;
        this.f40283d = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10;
        Serializable serializable = this.f40282c;
        Object obj2 = this.f40281b;
        Object obj3 = this.f40283d;
        switch (this.f40280a) {
            case 0:
                InterfaceC20458A coordinates = (InterfaceC20458A) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C19981l.m26525g(coordinates, "coordinates");
                float fMo6322q1 = ((InterfaceC4289c) obj2).mo6322q1((int) (coordinates.mo26997a() >> 32));
                if (C4292f.m6471a(fMo6322q1, 0) > 0) {
                    ((C19961C) serializable).f64584a = (fMo6322q1 - ((PlaylistEditCoverFragment) obj3).f40015c) / 2;
                }
                return Unit.f64582a;
            default:
                Serializable it = (Serializable) obj;
                C19981l.m26525g(it, "it");
                String str = it instanceof String ? (String) it : null;
                if (str == null) {
                    return Unit.f64582a;
                }
                int iM14365Y = C10075n.m14365Y((String[]) obj3, str);
                int i11 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj2;
                internalDebugSettingsFragment.getClass();
                int i12 = InternalDebugSettingsFragment.C14894e.f50786b[((EnumC5818w) serializable).ordinal()];
                if (i12 == 1) {
                    C19367B c19367b = C19367B.f61946a;
                    C19367B.m25674b().m25683h(C19367B.f61949d, str);
                } else if (i12 == 2) {
                    MediaPlaybackPreferences.FlavorSelection[] flavorSelectionArrValues = MediaPlaybackPreferences.FlavorSelection.values();
                    if (iM14365Y >= 0 && (i10 = iM14365Y + 1) < flavorSelectionArrValues.length) {
                        MediaPlaybackPreferences.FlavorSelection flavorSelection = flavorSelectionArrValues[i10];
                        InternalDebugSettingsFragment.m18999u1().settFlavorModeSelected(flavorSelection);
                        internalDebugSettingsFragment.f50757b.setValue(flavorSelection);
                    }
                } else if (i12 == 3) {
                    C19367B c19367b2 = C19367B.f61946a;
                    C19367B.m25674b().m25683h(C19367B.f61964s, str);
                } else if (i12 == 4) {
                    C19367B c19367b3 = C19367B.f61946a;
                    C19367B.m25674b().m25683h(C19367B.f61966u, str);
                } else {
                    if (i12 != 5) {
                        throw new C8537n();
                    }
                    C19367B c19367b4 = C19367B.f61946a;
                    C19367B.m25674b().m25683h(C19367B.f61951f, str);
                }
                internalDebugSettingsFragment.m19002v1().dismissSelectionDialog();
                return Unit.f64582a;
        }
    }
}
