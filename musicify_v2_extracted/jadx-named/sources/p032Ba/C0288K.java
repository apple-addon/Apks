package p032Ba;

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
import kotlin.jvm.internal.C19981l;
import p389Sb.C6138s1;
import p389Sb.InterfaceC6096m1;
import p437V.C6924Z;
import p477X.AbstractC7532U;
import p740l0.C20101t;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Ba.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0288K implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1012a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1013b;

    public /* synthetic */ C0288K(Object obj, int i10) {
        this.f1012a = i10;
        this.f1013b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f1013b;
        switch (this.f1012a) {
            case 0:
                return Integer.valueOf(((C6924Z) obj).m9316g());
            case 1:
                return Integer.valueOf(((AbstractC7532U) obj).mo9986o());
            case 2:
                C6138s1 c6138s1 = ((PlaylistEditCoverFragment) obj).f40016d;
                if (c6138s1 != null) {
                    InterfaceC6096m1.m8431a(c6138s1, null, 3);
                }
                return Unit.f64582a;
            case 3:
                ((FullScreenVideoActivity) obj).finish();
                return Unit.f64582a;
            case 4:
                return RadioViewModel.mInternalRecentsLiveResult_delegate$lambda$8((RadioViewModel) obj);
            case 5:
                int i10 = AudioQualityOptionsSettingsFragment.f50669c;
                AudioQualityOptionsSettingsFragment audioQualityOptionsSettingsFragment = (AudioQualityOptionsSettingsFragment) obj;
                String string = audioQualityOptionsSettingsFragment.getString(R.string.lossless_audio_kb_link);
                C19981l.m26524f(string, "getString(...)");
                try {
                    audioQualityOptionsSettingsFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string)));
                    break;
                } catch (ActivityNotFoundException unused) {
                }
                return Unit.f64582a;
            case 6:
                int i11 = SocialProfileRoomFragment.f51451c;
                ((SocialProfileRoomFragment) obj).m19145t1().loadMore();
                return Unit.f64582a;
            case 7:
                ((C20101t) obj).f64997Y.m28113f();
                return Boolean.TRUE;
            default:
                return ((Exception) obj).getMessage();
        }
    }
}
