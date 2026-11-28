package p283ne;

import android.content.Intent;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: renamed from: ne.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5546v extends AbstractDialogInterfaceOnClickListenerC5548x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f66048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GoogleApiActivity f66049b;

    public C5546v(Intent intent, GoogleApiActivity googleApiActivity) {
        this.f66048a = intent;
        this.f66049b = googleApiActivity;
    }

    @Override // p283ne.AbstractDialogInterfaceOnClickListenerC5548x
    public final void a() {
        Intent intent = this.f66048a;
        if (intent != null) {
            this.f66049b.startActivityForResult(intent, 2);
        }
    }
}
