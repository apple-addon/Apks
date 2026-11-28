package p279N5;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.room.C9491j;
import androidx.work.impl.utils.C9560d;
import com.apple.android.music.R;
import com.apple.android.music.common.C11506I;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.InappPayload;
import com.apple.android.music.model.notifications.InappPayloadAps;
import com.apple.android.music.newtab.NewTabFragment;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.profiles2.ArtistInfoFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.apple.android.music.social.fragments.SocialEditProfileFragment;
import com.apple.android.music.utils.C15483B0;
import com.apple.mediaservices.amsfacade.internal.AmsApiImpl;
import com.apple.mediaservices.amsuikit.pageview.sheets.ErrorViewKt;
import java.text.MessageFormat;
import java.util.Calendar;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p089E1.C0953M;
import p170I.C2075R0;
import p388Sa.C5815t;
import p418U.C6509L;
import p682i0.InterfaceC19036h;
import p740l0.C19998B;
import p786o1.C21004i;
import p803oi.InterfaceC21222a;
import p822q0.C21743H;
import p822q0.C21745I;
import p822q0.C21820p0;
import p822q0.C21822q0;
import p905v0.C23611a;
import p905v0.C23617g;
import p984z0.InterfaceC25614q0;

/* JADX INFO: renamed from: N5.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3847B implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13138a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13139b;

    public /* synthetic */ C3847B(Object obj, int i10) {
        this.f13138a = i10;
        this.f13139b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f8  */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InappPayload payload;
        boolean z10 = true;
        Object obj = this.f13139b;
        switch (this.f13138a) {
            case 0:
                C3848C c3848c = (C3848C) obj;
                c3848c.getClass();
                C9560d.m13949a(c3848c);
                return Unit.f64582a;
            case 1:
                int i10 = NewTabFragment.f46892c;
                ((NewTabFragment) obj).m16997t1().reload();
                return Unit.f64582a;
            case 2:
                return DownloadedMusicViewModel.querySections$lambda$9((DownloadedMusicViewModel) obj);
            case 3:
                return SettingsViewModel.getSignedOutAccountPreference$lambda$27((SettingsViewModel) obj);
            case 4:
                C9491j c9491j = (C9491j) obj;
                if (c9491j.f34266a.inCompatibilityMode$room_runtime_release() && !c9491j.f34266a.isOpenInternal()) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 5:
                ComponentCallbacksC9028o componentCallbacksC9028oRequireParentFragment = ((C11506I) obj).requireParentFragment();
                C19981l.m26524f(componentCallbacksC9028oRequireParentFragment, "requireParentFragment(...)");
                return componentCallbacksC9028oRequireParentFragment;
            case 6:
                int i11 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                Context context = internalDebugSettingsFragment.getContext();
                if (context != null) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(13, 60);
                    long timeInMillis = calendar.getTimeInMillis();
                    int i12 = internalDebugSettingsFragment.f50775k0 + 1;
                    internalDebugSettingsFragment.f50775k0 = i12;
                    String location = BannerTargetLocation.Browse.getLocation();
                    StringBuilder sbM31d = C0004e.m31d("{\"payloadType\":\"mercury:inapp\",\"payloadVersion\":1,\"payload\":{\"serialNumber\":\"", i12, "\",\"bundleId\":\"com.apple.Music\",\"commandType\":\"ADD\",\"bannerId\":\"", i12, "\",\"bannerSetId\":\"8952\",\"bannerTarget\":\"");
                    sbM31d.append(location);
                    sbM31d.append("\",\"payload\":{\"type\":\"PRIORITY\",\"notBefore\":\"0\",\"notAfter\":\"");
                    sbM31d.append(timeInMillis);
                    sbM31d.append("\",\"maxUsage\":2,\"priority\":2,\"template\":{\"parameters\":[{\"name\":\"compactText\",\"value\":\"radio 5262020 Co\"},{\"name\":\"text\",\"value\":\"Browse Banner ");
                    sbM31d.append(i12);
                    sbM31d.append("\"},{\"name\":\"actionType\",\"value\":\"FINANCE\"},{\"name\":\"actionUrl\",\"value\":\"https://finance-app.itunes.apple.com/subscribe?itsct=test-reshmy&itscg=50200\"},{\"name\":\"style\",\"value\":\"DEFAULT\"},{\"name\":\"type\",\"value\":\"BANNER\"}]}}}}");
                    InappPayloadAps inappPayloadApsM19284o = C15483B0.m19284o(sbM31d.toString());
                    if (inappPayloadApsM19284o != null) {
                        payload = inappPayloadApsM19284o.getPayload();
                    } else {
                        payload = null;
                    }
                } else {
                    payload = null;
                }
                if (context != null && payload != null) {
                    InappNotificationsDB.getInstance(context).handleInappNotification(payload);
                    new AlertDialog.Builder(context).setMessage(MessageFormat.format("Return to {2} tab to see the banner. Banner will expire {0} seconds from now, OR after being viewed {1} times.", 60, 2, BannerTargetLocation.Browse.toString())).setPositiveButton(R.string.ok, (DialogInterface.OnClickListener) null).show();
                }
                return Unit.f64582a;
            case 7:
                ((SocialEditProfileFragment) obj).m19136g1().deleteProfile();
                return Unit.f64582a;
            case 8:
                return AmsApiImpl.metricsIdentifierProvider_delegate$lambda$7((AmsApiImpl) obj);
            case 9:
                return ErrorViewKt.ErrorViewContents$lambda$6$lambda$5$lambda$4((InterfaceC21222a) obj);
            case 10:
                return ((InterfaceC19036h) obj).mo25090Y();
            case 11:
                return ((C19998B) obj).m26536a();
            case 12:
                int i13 = ArtistFragment.f49161f;
                ((ArtistFragment) obj).reload();
                return Unit.f64582a;
            case 13:
                int i14 = ArtistInfoFragment.f49171b;
                ArtistInfoFragment artistInfoFragment = (ArtistInfoFragment) obj;
                if (artistInfoFragment.isAdded()) {
                    C0953M.m1666g(artistInfoFragment).m6721f();
                }
                return Unit.f64582a;
            case 14:
                C21745I c21745i = (C21745I) obj;
                if (((C21820p0) C21004i.m27763a(c21745i, C21822q0.f70956a)) == null) {
                    C23611a c23611a = c21745i.f70664W;
                    if (c23611a != null) {
                        c21745i.m27775s2(c23611a);
                    }
                    c21745i.f70664W = null;
                } else if (c21745i.f70664W == null) {
                    C21743H c21743h = new C21743H(c21745i);
                    C5815t c5815t = new C5815t(c21745i, 7);
                    C2075R0<Float> c2075r0 = C23617g.f78872a;
                    C23611a c23611a2 = new C23611a(c21745i.f70660Q, c21745i.f70661T, c21745i.f70662U, c21743h, c5815t);
                    c21745i.m27774r2(c23611a2);
                    c21745i.f70664W = c23611a2;
                }
                return Unit.f64582a;
            case 15:
                return Integer.valueOf(((C6509L) obj).m8759j().mo8801k());
            default:
                return Float.valueOf(((InterfaceC25614q0) obj).mo31756a());
        }
    }
}
