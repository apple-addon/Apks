package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import de.AbstractC18125f;
import kotlin.jvm.internal.C19981l;
import p758m2.C20565g;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10949Y extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final ColorDrawable f40230b;

    /* JADX INFO: renamed from: c */
    public final int f40231c;

    /* JADX INFO: renamed from: d */
    public final String f40232d;

    /* JADX INFO: renamed from: e */
    public final float f40233e;

    /* JADX INFO: renamed from: f */
    public final Typeface f40234f;

    /* JADX INFO: renamed from: g */
    public final Paint f40235g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ ManageCollaboratorsFragment f40236h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10949Y(ManageCollaboratorsFragment manageCollaboratorsFragment) {
        Resources resources;
        super(11);
        this.f40236h = manageCollaboratorsFragment;
        this.f40230b = new ColorDrawable();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.f40231c = (int) AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.default_padding);
        String string = AppleMusicApplication.C10541a.m15193a().getResources().getString(R.string.collaboration_remove);
        C19981l.m26524f(string, "getString(...)");
        this.f40232d = string;
        Context context = manageCollaboratorsFragment.getContext();
        this.f40233e = TypedValue.applyDimension(2, 17.0f, (context == null || (resources = context.getResources()) == null) ? null : resources.getDisplayMetrics());
        this.f40234f = C20565g.m27112a(AppleMusicApplication.C10541a.m15193a(), R.font.regular);
        this.f40235g = new Paint();
    }
}
