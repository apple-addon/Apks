package O4;

import Sb.N2;
import android.os.Bundle;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.commerce.fragments.C3371e;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.listennow.RecommendationHelper;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import kotlin.Unit;
import p331q0.C5765j;
import p466x0.G0;
import p506z0.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14598b;

    public /* synthetic */ C(Object obj, int i10) {
        this.f14597a = i10;
        this.f14598b = obj;
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final Object invoke() {
        int i10 = 1;
        Object obj = this.f14598b;
        switch (this.f14597a) {
            case 0:
                String str = (String) ((E) obj).l.getValue();
                if (str != null) {
                    return new Gj.n(str, Gj.q.IGNORE_CASE);
                }
                return null;
            case 1:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                PlaylistFragment playlistFragment = (PlaylistFragment) obj;
                return new com.apple.android.music.collection.mediaapi.fragment.B(playlistFragment.B1(), c0.a(playlistFragment.B1()));
            case 2:
                MediatorLiveData mediatorLiveData = new MediatorLiveData();
                mediatorLiveData.observeForever(new C3371e((RecommendationHelper) obj, i10));
                return mediatorLiveData;
            case 3:
                return com.apple.android.music.radio2.w.v1((com.apple.android.music.radio2.w) obj);
            case 4:
                int i11 = SocialProfileFragment.f50066g;
                Bundle bundle = new Bundle();
                bundle.putBoolean("is.fragment.standalone", true);
                bundle.putString(Event.PAGE_CONTEXT, "Profile");
                M9.p.p(E1.M.g((SocialProfileFragment) obj), R.id.social_onboarding_follow_friends, bundle, null, null, 12);
                return Unit.f62964a;
            case 5:
                return A.b.e("accept: onclick setSocialProfileAdditionalSettings error ", ((Throwable) obj).getMessage());
            case 6:
                C5765j c5765j = (C5765j) obj;
                T value = c5765j.f69209i.getValue();
                if (value != 0) {
                    return value;
                }
                float fA = c5765j.f69207g.a();
                boolean zIsNaN = Float.isNaN(fA);
                C0 c10 = c5765j.f69205e;
                if (zIsNaN) {
                    return c10.getValue();
                }
                T value2 = c10.getValue();
                p331q0.J jB = c5765j.b();
                float fC = jB.c(value2);
                float fFloatValue = ((Number) c5765j.f69202b.invoke()).floatValue();
                if (fC != fA && !Float.isNaN(fC)) {
                    N2 n10 = c5765j.f69201a;
                    if (fC < fA) {
                        if (0.0f >= fFloatValue) {
                            Object objA = jB.a(fA, true);
                            kotlin.jvm.internal.l.d(objA);
                            return objA;
                        }
                        Object objA2 = jB.a(fA, true);
                        kotlin.jvm.internal.l.d(objA2);
                        if (fA >= Math.abs(Math.abs(((Number) n10.invoke(Float.valueOf(Math.abs(jB.c(objA2) - fC)))).floatValue()) + fC)) {
                            return objA2;
                        }
                    } else {
                        if (0.0f <= (-fFloatValue)) {
                            Object objA3 = jB.a(fA, false);
                            kotlin.jvm.internal.l.d(objA3);
                            return objA3;
                        }
                        Object objA4 = jB.a(fA, false);
                        kotlin.jvm.internal.l.d(objA4);
                        float fAbs = Math.abs(fC - Math.abs(((Number) n10.invoke(Float.valueOf(Math.abs(fC - jB.c(objA4))))).floatValue()));
                        if (fA >= 0.0f ? fA <= fAbs : Math.abs(fA) >= fAbs) {
                            return objA4;
                        }
                    }
                }
                return value2;
            default:
                return new O1.f(O1.q.m(G0.f82516f, G0.f82517g, ((G0.b) obj).invoke()));
        }
    }
}
