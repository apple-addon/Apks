package Vb;

import com.apple.android.music.playback.reporting.PlayActivityHelper;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask;
import com.apple.mediaservices.amskit.bindings.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.webcontainers.JSAccountOption;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class N implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23818a;

    public /* synthetic */ N(int i10) {
        this.f23818a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f23818a) {
            case 0:
                ((Integer) obj).getClass();
                return -70;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment.u1().setPAFWriteToFile(zBooleanValue);
                if (!zBooleanValue) {
                    PlayActivityHelper.deletePAFLog();
                }
                return Unit.f62964a;
            case 2:
                return CredentialsAuthenticateTask.perform$lambda$3((AuthenticateResult) obj);
            case 3:
                return JSAccountOption.resolveAccountWithContextFallback$lambda$2((MediaAccountAdaptor) obj);
            case 4:
                kotlin.jvm.internal.l.g((p088dk.a) obj, "<this>");
                return Unit.f62964a;
            default:
                return "\"" + obj + "\"";
        }
    }

    public /* synthetic */ N(InternalDebugSettingsFragment internalDebugSettingsFragment) {
        this.f23818a = 1;
    }
}
