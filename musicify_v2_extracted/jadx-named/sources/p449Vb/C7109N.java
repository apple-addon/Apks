package p449Vb;

import com.apple.android.music.playback.reporting.PlayActivityHelper;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask;
import com.apple.mediaservices.amskit.bindings.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.webcontainers.JSAccountOption;
import dk.C18173a;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Vb.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7109N implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24128a;

    public /* synthetic */ C7109N(int i10) {
        this.f24128a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f24128a) {
            case 0:
                ((Integer) obj).getClass();
                return -70;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment.m18999u1().setPAFWriteToFile(zBooleanValue);
                if (!zBooleanValue) {
                    PlayActivityHelper.deletePAFLog();
                }
                return Unit.f64582a;
            case 2:
                return CredentialsAuthenticateTask.perform$lambda$3((AuthenticateResult) obj);
            case 3:
                return JSAccountOption.resolveAccountWithContextFallback$lambda$2((MediaAccountAdaptor) obj);
            case 4:
                C19981l.m26525g((C18173a) obj, "<this>");
                return Unit.f64582a;
            default:
                return "\"" + obj + "\"";
        }
    }

    public /* synthetic */ C7109N(InternalDebugSettingsFragment internalDebugSettingsFragment) {
        this.f24128a = 1;
    }
}
