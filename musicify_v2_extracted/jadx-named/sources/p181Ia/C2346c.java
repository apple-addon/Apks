package p181Ia;

import android.graphics.drawable.ColorDrawable;
import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import p160Ha.InterfaceC1910a;

/* JADX INFO: renamed from: Ia.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2346c extends AbstractC2345b.b<AbstractC10469w<?>> {

    /* JADX INFO: renamed from: a */
    public final ColorDrawable f7633a = new ColorDrawable();

    /* JADX INFO: renamed from: b */
    public final int f7634b;

    /* JADX INFO: renamed from: c */
    public boolean f7635c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC1910a f7636d;

    public C2346c(InterfaceC1910a interfaceC1910a) {
        this.f7636d = interfaceC1910a;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.f7634b = (int) AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.default_padding);
        this.f7635c = true;
    }
}
