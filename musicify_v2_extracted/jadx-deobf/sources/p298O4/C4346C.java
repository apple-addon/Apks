package p298O4;

import android.os.Bundle;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10785B;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.commerce.fragments.C11383e;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.listennow.RecommendationHelper;
import com.apple.android.music.radio2.C14262w;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p089E1.C0953M;
import p149Gj.C1723n;
import p149Gj.EnumC1726q;
import p262M9.C3671p;
import p295O1.C4292f;
import p295O1.C4303q;
import p389Sb.C5916N2;
import p803oi.InterfaceC21222a;
import p822q0.C21807j;
import p822q0.InterfaceC21747J;
import p941x0.C24777G0;
import p984z0.C25512C0;

/* JADX INFO: renamed from: O4.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4346C implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14783a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14784b;

    public /* synthetic */ C4346C(Object obj, int i10) {
        this.f14783a = i10;
        this.f14784b = obj;
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        int i10 = 1;
        Object obj = this.f14784b;
        switch (this.f14783a) {
            case 0:
                String str = (String) ((C4348E) obj).f14804l.getValue();
                if (str != null) {
                    return new C1723n(str, EnumC1726q.IGNORE_CASE);
                }
                return null;
            case 1:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                PlaylistFragment playlistFragment = (PlaylistFragment) obj;
                return new C10785B(playlistFragment.m15531B1(), C9161c0.m12808a(playlistFragment.m15531B1()));
            case 2:
                MediatorLiveData mediatorLiveData = new MediatorLiveData();
                mediatorLiveData.observeForever(new C11383e((RecommendationHelper) obj, i10));
                return mediatorLiveData;
            case 3:
                return C14262w.m17699v1((C14262w) obj);
            case 4:
                int i11 = SocialProfileFragment.f51437g;
                Bundle bundle = new Bundle();
                bundle.putBoolean("is.fragment.standalone", true);
                bundle.putString(Event.PAGE_CONTEXT, "Profile");
                C3671p.m5699p(C0953M.m1666g((SocialProfileFragment) obj), R.id.social_onboarding_follow_friends, bundle, null, null, 12);
                return Unit.f64582a;
            case 5:
                return C0001b.m5e("accept: onclick setSocialProfileAdditionalSettings error ", ((Throwable) obj).getMessage());
            case 6:
                C21807j c21807j = (C21807j) obj;
                T value = c21807j.f70909i.getValue();
                if (value != 0) {
                    return value;
                }
                float fMo31756a = c21807j.f70907g.mo31756a();
                boolean zIsNaN = Float.isNaN(fMo31756a);
                C25512C0 c25512c0 = c21807j.f70905e;
                if (zIsNaN) {
                    return c25512c0.getValue();
                }
                T value2 = c25512c0.getValue();
                InterfaceC21747J interfaceC21747JM28491b = c21807j.m28491b();
                float fMo28466c = interfaceC21747JM28491b.mo28466c(value2);
                float fFloatValue = ((Number) c21807j.f70902b.invoke()).floatValue();
                if (fMo28466c != fMo31756a && !Float.isNaN(fMo28466c)) {
                    C5916N2 c5916n2 = c21807j.f70901a;
                    if (fMo28466c < fMo31756a) {
                        if (0.0f >= fFloatValue) {
                            Object objMo28464a = interfaceC21747JM28491b.mo28464a(fMo31756a, true);
                            C19981l.m26522d(objMo28464a);
                            return objMo28464a;
                        }
                        Object objMo28464a2 = interfaceC21747JM28491b.mo28464a(fMo31756a, true);
                        C19981l.m26522d(objMo28464a2);
                        if (fMo31756a >= Math.abs(Math.abs(((Number) c5916n2.invoke(Float.valueOf(Math.abs(interfaceC21747JM28491b.mo28466c(objMo28464a2) - fMo28466c)))).floatValue()) + fMo28466c)) {
                            return objMo28464a2;
                        }
                    } else {
                        if (0.0f <= (-fFloatValue)) {
                            Object objMo28464a3 = interfaceC21747JM28491b.mo28464a(fMo31756a, false);
                            C19981l.m26522d(objMo28464a3);
                            return objMo28464a3;
                        }
                        Object objMo28464a4 = interfaceC21747JM28491b.mo28464a(fMo31756a, false);
                        C19981l.m26522d(objMo28464a4);
                        float fAbs = Math.abs(fMo28466c - Math.abs(((Number) c5916n2.invoke(Float.valueOf(Math.abs(fMo28466c - interfaceC21747JM28491b.mo28466c(objMo28464a4))))).floatValue()));
                        if (fMo31756a >= 0.0f ? fMo31756a <= fAbs : Math.abs(fMo31756a) >= fAbs) {
                            return objMo28464a4;
                        }
                    }
                }
                return value2;
            default:
                return new C4292f(C4303q.m6514m(C24777G0.f84361f, C24777G0.f84362g, ((C24777G0.b) obj).invoke()));
        }
    }
}
