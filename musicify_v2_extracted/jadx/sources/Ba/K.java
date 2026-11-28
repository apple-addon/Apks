package Ba;

import Sb.C2279s1;
import Sb.InterfaceC2238m1;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.radio2.RadioViewModel;
import com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileRoomFragment;
import kotlin.Unit;
import p233l0.C5305t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class K implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1031b;

    public /* synthetic */ K(Object obj, int i10) {
        this.f1030a = i10;
        this.f1031b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f1031b;
        switch (this.f1030a) {
            case 0:
                return Integer.valueOf(((V.Z) obj).g());
            case 1:
                return Integer.valueOf(((X.U) obj).o());
            case 2:
                C2279s1 c2279s1 = ((PlaylistEditCoverFragment) obj).f38845d;
                if (c2279s1 != null) {
                    InterfaceC2238m1.a(c2279s1, null, 3);
                }
                return Unit.f62964a;
            case 3:
                ((FullScreenVideoActivity) obj).finish();
                return Unit.f62964a;
            case 4:
                return RadioViewModel.mInternalRecentsLiveResult_delegate$lambda$8((RadioViewModel) obj);
            case 5:
                int i10 = AudioQualityOptionsSettingsFragment.f49300c;
                AudioQualityOptionsSettingsFragment audioQualityOptionsSettingsFragment = (AudioQualityOptionsSettingsFragment) obj;
                String string = audioQualityOptionsSettingsFragment.getString(R.string.lossless_audio_kb_link);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                try {
                    audioQualityOptionsSettingsFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string)));
                    break;
                } catch (ActivityNotFoundException unused) {
                }
                return Unit.f62964a;
            case 6:
                int i11 = SocialProfileRoomFragment.f50080c;
                ((SocialProfileRoomFragment) obj).t1().loadMore();
                return Unit.f62964a;
            case 7:
                ((C5305t) obj).f63374Y.f();
                return Boolean.TRUE;
            default:
                return ((Exception) obj).getMessage();
        }
    }
}
