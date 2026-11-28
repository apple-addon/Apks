package com.airbnb.epoxy;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import com.apple.android.music.C15602v0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10949Y;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.airbnb.epoxy.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10389G extends AbstractC10378C<AbstractC10469w> {

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C10949Y f37983h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C10390H f37984j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10389G(C10390H c10390h, C10949Y c10949y) {
        super(null, AbstractC10469w.class);
        this.f37984j = c10390h;
        this.f37983h = c10949y;
    }

    @Override // com.airbnb.epoxy.AbstractC10378C
    /* JADX INFO: renamed from: D */
    public final void mo3711D(int i10, int i11, View view, AbstractC10469w abstractC10469w) {
        C10949Y c10949y = this.f37983h;
        boolean z10 = abstractC10469w instanceof C15602v0;
        C15602v0 c15602v0 = z10 ? (C15602v0) abstractC10469w : null;
        int i12 = c15602v0 != null ? c15602v0.f52888V : -1;
        if (i12 >= 0) {
            ManageCollaboratorsFragment manageCollaboratorsFragment = c10949y.f40236h;
            ManageCollabViewModel manageCollabViewModelM15497d1 = manageCollaboratorsFragment.m15497d1();
            C15602v0 c15602v1 = z10 ? (C15602v0) abstractC10469w : null;
            if (!manageCollabViewModelM15497d1.isSelfProfile(c15602v1 != null ? c15602v1.f52885Q : null)) {
                ManageCollabViewModel manageCollabViewModelM15497d2 = manageCollaboratorsFragment.m15497d1();
                Context contextRequireContext = manageCollaboratorsFragment.requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                manageCollabViewModelM15497d2.getRemoveCollabDialogBuilder(contextRequireContext, abstractC10469w != null ? Long.valueOf(abstractC10469w.f38181a) : null, Integer.valueOf(i12)).mo15725a().show(manageCollaboratorsFragment.getChildFragmentManager(), "b");
                return;
            }
            ManageCollabViewModel manageCollabViewModelM15497d3 = manageCollaboratorsFragment.m15497d1();
            Context contextRequireContext2 = manageCollaboratorsFragment.requireContext();
            C19981l.m26524f(contextRequireContext2, "requireContext(...)");
            MediaEntity collaboratorItem = manageCollaboratorsFragment.m15497d1().getCollaboratorItem();
            manageCollabViewModelM15497d3.getLeaveCollabDialogBuilder(contextRequireContext2, collaboratorItem != null ? collaboratorItem.getId() : null, abstractC10469w != null ? Long.valueOf(abstractC10469w.f38181a) : null).mo15725a().show(manageCollaboratorsFragment.getChildFragmentManager(), "b");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10378C
    /* JADX INFO: renamed from: E */
    public final void mo3712E(AbstractC10469w abstractC10469w, View view, float f10, Canvas canvas) {
        C10949Y c10949y = this.f37983h;
        ColorDrawable colorDrawable = c10949y.f40230b;
        if (f10 < 0.0f && view != null) {
            C19981l.m26523e(colorDrawable, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
            colorDrawable.setColor(view.getContext().getColor(R.color.swipe_delete_action_bg));
            colorDrawable.setBounds(view.getRight() - ((int) (Math.abs(f10) * view.getRight())), view.getTop(), view.getRight(), view.getBottom());
        }
        if (canvas != null) {
            colorDrawable.draw(canvas);
        }
        if (view != null) {
            int bottom = view.getBottom() - view.getTop();
            float right = (view.getRight() - (Math.abs(f10) * view.getRight())) + c10949y.f40231c;
            float top = (bottom / 2) + view.getTop();
            float f11 = c10949y.f40233e;
            float f12 = (f11 / 4) + top;
            Paint paint = c10949y.f40235g;
            paint.setColor(-1);
            paint.setColorFilter(new LightingColorFilter(-1, 0));
            paint.setTextSize(f11);
            paint.setAntiAlias(true);
            paint.setTypeface(c10949y.f40234f);
            if (canvas != null) {
                canvas.drawText(c10949y.f40232d, right, f12, paint);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    @Override // com.airbnb.epoxy.AbstractC10378C
    /* JADX INFO: renamed from: y */
    public final boolean mo3719y(AbstractC10469w<?> abstractC10469w) {
        boolean z10;
        List<Class<? extends AbstractC10469w>> list = this.f37984j.f37986b;
        if (list.size() == 1 ? this.f37948e.isInstance(abstractC10469w) : list.contains(abstractC10469w.getClass())) {
            C10949Y c10949y = this.f37983h;
            C15602v0 c15602v0 = abstractC10469w instanceof C15602v0 ? (C15602v0) abstractC10469w : null;
            if (c15602v0 != null) {
                ManageCollaboratorsFragment manageCollaboratorsFragment = c10949y.f40236h;
                if ((!manageCollaboratorsFragment.m15497d1().isHost() || manageCollaboratorsFragment.m15497d1().isSelfProfile(c15602v0.f52885Q)) && !(!manageCollaboratorsFragment.m15497d1().isHost() && manageCollaboratorsFragment.m15497d1().isSelfProfile(c15602v0.f52885Q) && C19981l.m26521c(c15602v0.f52882H, Boolean.FALSE))) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    @Override // com.airbnb.epoxy.InterfaceC10422g
    /* JADX INFO: renamed from: z */
    public final int mo3720z() {
        return this.f37984j.f37985a;
    }

    @Override // com.airbnb.epoxy.AbstractC10378C
    /* JADX INFO: renamed from: F */
    public final void mo3713F() {
    }

    @Override // com.airbnb.epoxy.AbstractC10378C
    /* JADX INFO: renamed from: x */
    public final void mo3718x(AbstractC10469w abstractC10469w, View view) {
    }

    @Override // com.airbnb.epoxy.AbstractC10378C
    /* JADX INFO: renamed from: G */
    public final void mo3714G(AbstractC10469w abstractC10469w, View view, int i10) {
    }
}
