package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorDrawable f39054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f39056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f39057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Typeface f39058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f39059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ManageCollaboratorsFragment f39060h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(ManageCollaboratorsFragment manageCollaboratorsFragment) {
        Resources resources;
        super(11);
        this.f39060h = manageCollaboratorsFragment;
        this.f39054b = new ColorDrawable();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        this.f39055c = (int) AppleMusicApplication.a.a().getResources().getDimension(R.dimen.default_padding);
        String string = AppleMusicApplication.a.a().getResources().getString(R.string.collaboration_remove);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        this.f39056d = string;
        Context context = manageCollaboratorsFragment.getContext();
        this.f39057e = TypedValue.applyDimension(2, 17.0f, (context == null || (resources = context.getResources()) == null) ? null : resources.getDisplayMetrics());
        this.f39058f = p253m2.g.a(AppleMusicApplication.a.a(), R.font.regular);
        this.f39059g = new Paint();
    }
}
