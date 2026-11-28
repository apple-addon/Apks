package I;

import com.apple.android.music.settings2.model.AccountSettingsViewModel;
import com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder;
import com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6767a;

    public /* synthetic */ h1(int i10) {
        this.f6767a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f6767a) {
            case 0:
                r rVar = (r) obj;
                return new U0.d(rVar.f6840a, rVar.f6841b, rVar.f6842c, rVar.f6843d);
            case 1:
                return AccountSettingsViewModel.getPreferenceItems$lambda$14(((Boolean) obj).booleanValue());
            case 2:
                ((Integer) obj).getClass();
                return 70;
            case 3:
                return Unit.f62964a;
            case 4:
                return EncodeHTTPRequestTask.OptionsBuilder.Companion.make$lambda$0((EncodeHTTPRequestTaskOptionsBuilder) obj);
            default:
                return Unit.f62964a;
        }
    }
}
