package ne;

import android.content.Intent;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: renamed from: ne.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20865v extends AbstractDialogInterfaceOnClickListenerC20867x {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f67706a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GoogleApiActivity f67707b;

    public C20865v(Intent intent, GoogleApiActivity googleApiActivity) {
        this.f67706a = intent;
        this.f67707b = googleApiActivity;
    }

    @Override // ne.AbstractDialogInterfaceOnClickListenerC20867x
    /* JADX INFO: renamed from: a */
    public final void mo27436a() {
        Intent intent = this.f67706a;
        if (intent != null) {
            this.f67707b.startActivityForResult(intent, 2);
        }
    }
}
