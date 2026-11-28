package p695if;

import android.annotation.TargetApi;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.C17581a;
import com.google.android.material.chip.Chip;

/* JADX INFO: renamed from: if.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19173b extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Chip f61409a;

    public C19173b(Chip chip) {
        this.f61409a = chip;
    }

    @Override // android.view.ViewOutlineProvider
    @TargetApi(21)
    public final void getOutline(View view, Outline outline) {
        C17581a c17581a = this.f61409a.f56010e;
        if (c17581a != null) {
            c17581a.getOutline(outline);
        } else {
            outline.setAlpha(0.0f);
        }
    }
}
