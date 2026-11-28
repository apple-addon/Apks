package N5;

import I.R0;
import Sa.C2145t;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.room.C2976j;
import com.apple.android.music.R;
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
import com.apple.android.music.utils.B0;
import com.apple.mediaservices.amsfacade.internal.AmsApiImpl;
import com.apple.mediaservices.amsuikit.pageview.sheets.ErrorViewKt;
import java.text.MessageFormat;
import java.util.Calendar;
import kotlin.Unit;
import p291o1.C5567i;
import p331q0.C5778p0;
import p331q0.C5780q0;
import p506z0.InterfaceC6995q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12976b;

    public /* synthetic */ B(Object obj, int i10) {
        this.f12975a = i10;
        this.f12976b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f8  */
    @Override // p308oi.a
    public final Object invoke() {
        InappPayload payload;
        boolean z10 = true;
        Object obj = this.f12976b;
        switch (this.f12975a) {
            case 0:
                C c10 = (C) obj;
                c10.getClass();
                androidx.work.impl.utils.d.a(c10);
                return Unit.f62964a;
            case 1:
                int i10 = NewTabFragment.f45643c;
                ((NewTabFragment) obj).t1().reload();
                return Unit.f62964a;
            case 2:
                return DownloadedMusicViewModel.querySections$lambda$9((DownloadedMusicViewModel) obj);
            case 3:
                return SettingsViewModel.getSignedOutAccountPreference$lambda$27((SettingsViewModel) obj);
            case 4:
                C2976j c2976j = (C2976j) obj;
                if (c2976j.f33751a.inCompatibilityMode$room_runtime_release() && !c2976j.f33751a.isOpenInternal()) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 5:
                ComponentCallbacksC2867o componentCallbacksC2867oRequireParentFragment = ((com.apple.android.music.common.I) obj).requireParentFragment();
                kotlin.jvm.internal.l.f(componentCallbacksC2867oRequireParentFragment, "requireParentFragment(...)");
                return componentCallbacksC2867oRequireParentFragment;
            case 6:
                int i11 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                Context context = internalDebugSettingsFragment.getContext();
                if (context != null) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(13, 60);
                    long timeInMillis = calendar.getTimeInMillis();
                    int i12 = internalDebugSettingsFragment.f49406k0 + 1;
                    internalDebugSettingsFragment.f49406k0 = i12;
                    String location = BannerTargetLocation.Browse.getLocation();
                    StringBuilder sbD = A.e.d("{\"payloadType\":\"mercury:inapp\",\"payloadVersion\":1,\"payload\":{\"serialNumber\":\"", i12, "\",\"bundleId\":\"com.apple.Music\",\"commandType\":\"ADD\",\"bannerId\":\"", i12, "\",\"bannerSetId\":\"8952\",\"bannerTarget\":\"");
                    sbD.append(location);
                    sbD.append("\",\"payload\":{\"type\":\"PRIORITY\",\"notBefore\":\"0\",\"notAfter\":\"");
                    sbD.append(timeInMillis);
                    sbD.append("\",\"maxUsage\":2,\"priority\":2,\"template\":{\"parameters\":[{\"name\":\"compactText\",\"value\":\"radio 5262020 Co\"},{\"name\":\"text\",\"value\":\"Browse Banner ");
                    sbD.append(i12);
                    sbD.append("\"},{\"name\":\"actionType\",\"value\":\"FINANCE\"},{\"name\":\"actionUrl\",\"value\":\"https://finance-app.itunes.apple.com/subscribe?itsct=test-reshmy&itscg=50200\"},{\"name\":\"style\",\"value\":\"DEFAULT\"},{\"name\":\"type\",\"value\":\"BANNER\"}]}}}}");
                    InappPayloadAps inappPayloadApsO = B0.o(sbD.toString());
                    if (inappPayloadApsO != null) {
                        payload = inappPayloadApsO.getPayload();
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
                return Unit.f62964a;
            case 7:
                ((SocialEditProfileFragment) obj).g1().deleteProfile();
                return Unit.f62964a;
            case 8:
                return AmsApiImpl.metricsIdentifierProvider_delegate$lambda$7((AmsApiImpl) obj);
            case 9:
                return ErrorViewKt.ErrorViewContents$lambda$6$lambda$5$lambda$4((p308oi.a) obj);
            case 10:
                return ((p172i0.h) obj).Y();
            case 11:
                return ((p233l0.B) obj).a();
            case 12:
                int i13 = ArtistFragment.f47871f;
                ((ArtistFragment) obj).reload();
                return Unit.f62964a;
            case 13:
                int i14 = ArtistInfoFragment.f47881b;
                ArtistInfoFragment artistInfoFragment = (ArtistInfoFragment) obj;
                if (artistInfoFragment.isAdded()) {
                    E1.M.g(artistInfoFragment).f();
                }
                return Unit.f62964a;
            case 14:
                p331q0.I i15 = (p331q0.I) obj;
                if (((C5778p0) C5567i.a(i15, C5780q0.f69255a)) == null) {
                    p428v0.a aVar = i15.f68967W;
                    if (aVar != null) {
                        i15.s2(aVar);
                    }
                    i15.f68967W = null;
                } else if (i15.f68967W == null) {
                    p331q0.H h3 = new p331q0.H(i15);
                    C2145t c2145t = new C2145t(i15, 7);
                    R0<Float> r10 = p428v0.g.f77116a;
                    p428v0.a aVar2 = new p428v0.a(i15.f68963Q, i15.f68964T, i15.f68965U, h3, c2145t);
                    i15.r2(aVar2);
                    i15.f68967W = aVar2;
                }
                return Unit.f62964a;
            case 15:
                return Integer.valueOf(((U.L) obj).j().k());
            default:
                return Float.valueOf(((InterfaceC6995q0) obj).a());
        }
    }
}
