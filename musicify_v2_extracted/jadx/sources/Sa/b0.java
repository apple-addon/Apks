package Sa;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.settings2.model.SettingsViewModel;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19264c;

    public /* synthetic */ b0(Object obj, int i10, Object obj2) {
        this.f19262a = i10;
        this.f19263b = obj;
        this.f19264c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19262a) {
            case 0:
                return SettingsViewModel.getAboutCategory$lambda$21((p308oi.q) this.f19263b, (SettingsViewModel) this.f19264c);
            default:
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                Context context = (Context) this.f19263b;
                intent.setData(Uri.fromParts("package", context.getPackageName(), null));
                intent.addFlags(268435456);
                context.startActivity(intent);
                ((p308oi.a) this.f19264c).invoke();
                return Unit.f62964a;
        }
    }
}
