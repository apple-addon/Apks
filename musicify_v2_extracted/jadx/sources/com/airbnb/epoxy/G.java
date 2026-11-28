package com.airbnb.epoxy;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import com.apple.android.music.C4189v0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends C<AbstractC3245w> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.Y f37397h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H f37398j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(H h3, com.apple.android.music.collection.mediaapi.fragment.Y y10) {
        super(null, AbstractC3245w.class);
        this.f37398j = h3;
        this.f37397h = y10;
    }

    @Override // com.airbnb.epoxy.C
    public final void D(int i10, int i11, View view, AbstractC3245w abstractC3245w) {
        com.apple.android.music.collection.mediaapi.fragment.Y y10 = this.f37397h;
        boolean z10 = abstractC3245w instanceof C4189v0;
        C4189v0 c4189v0 = z10 ? (C4189v0) abstractC3245w : null;
        int i12 = c4189v0 != null ? c4189v0.f51504V : -1;
        if (i12 >= 0) {
            ManageCollaboratorsFragment manageCollaboratorsFragment = y10.f39060h;
            ManageCollabViewModel manageCollabViewModelD1 = manageCollaboratorsFragment.d1();
            C4189v0 c4189v1 = z10 ? (C4189v0) abstractC3245w : null;
            if (!manageCollabViewModelD1.isSelfProfile(c4189v1 != null ? c4189v1.f51501Q : null)) {
                ManageCollabViewModel manageCollabViewModelD2 = manageCollaboratorsFragment.d1();
                Context contextRequireContext = manageCollaboratorsFragment.requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                manageCollabViewModelD2.getRemoveCollabDialogBuilder(contextRequireContext, abstractC3245w != null ? Long.valueOf(abstractC3245w.f37592a) : null, Integer.valueOf(i12)).a().show(manageCollaboratorsFragment.getChildFragmentManager(), "b");
                return;
            }
            ManageCollabViewModel manageCollabViewModelD3 = manageCollaboratorsFragment.d1();
            Context contextRequireContext2 = manageCollaboratorsFragment.requireContext();
            kotlin.jvm.internal.l.f(contextRequireContext2, "requireContext(...)");
            MediaEntity collaboratorItem = manageCollaboratorsFragment.d1().getCollaboratorItem();
            manageCollabViewModelD3.getLeaveCollabDialogBuilder(contextRequireContext2, collaboratorItem != null ? collaboratorItem.getId() : null, abstractC3245w != null ? Long.valueOf(abstractC3245w.f37592a) : null).a().show(manageCollaboratorsFragment.getChildFragmentManager(), "b");
        }
    }

    @Override // com.airbnb.epoxy.C
    public final void E(AbstractC3245w abstractC3245w, View view, float f10, Canvas canvas) {
        com.apple.android.music.collection.mediaapi.fragment.Y y10 = this.f37397h;
        ColorDrawable colorDrawable = y10.f39054b;
        if (f10 < 0.0f && view != null) {
            kotlin.jvm.internal.l.e(colorDrawable, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
            colorDrawable.setColor(view.getContext().getColor(R.color.swipe_delete_action_bg));
            colorDrawable.setBounds(view.getRight() - ((int) (Math.abs(f10) * view.getRight())), view.getTop(), view.getRight(), view.getBottom());
        }
        if (canvas != null) {
            colorDrawable.draw(canvas);
        }
        if (view != null) {
            int bottom = view.getBottom() - view.getTop();
            float right = (view.getRight() - (Math.abs(f10) * view.getRight())) + y10.f39055c;
            float top = (bottom / 2) + view.getTop();
            float f11 = y10.f39057e;
            float f12 = (f11 / 4) + top;
            Paint paint = y10.f39059g;
            paint.setColor(-1);
            paint.setColorFilter(new LightingColorFilter(-1, 0));
            paint.setTextSize(f11);
            paint.setAntiAlias(true);
            paint.setTypeface(y10.f39058f);
            if (canvas != null) {
                canvas.drawText(y10.f39056d, right, f12, paint);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    @Override // com.airbnb.epoxy.C
    public final boolean y(AbstractC3245w<?> abstractC3245w) {
        boolean z10;
        List<Class<? extends AbstractC3245w>> list = this.f37398j.f37400b;
        if (list.size() == 1 ? this.f37364e.isInstance(abstractC3245w) : list.contains(abstractC3245w.getClass())) {
            com.apple.android.music.collection.mediaapi.fragment.Y y10 = this.f37397h;
            C4189v0 c4189v0 = abstractC3245w instanceof C4189v0 ? (C4189v0) abstractC3245w : null;
            if (c4189v0 != null) {
                ManageCollaboratorsFragment manageCollaboratorsFragment = y10.f39060h;
                if ((!manageCollaboratorsFragment.d1().isHost() || manageCollaboratorsFragment.d1().isSelfProfile(c4189v0.f51501Q)) && !(!manageCollaboratorsFragment.d1().isHost() && manageCollaboratorsFragment.d1().isSelfProfile(c4189v0.f51501Q) && kotlin.jvm.internal.l.c(c4189v0.f51498H, Boolean.FALSE))) {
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

    @Override // com.airbnb.epoxy.InterfaceC3230g
    public final int z() {
        return this.f37398j.f37399a;
    }

    @Override // com.airbnb.epoxy.C
    public final void F() {
    }

    @Override // com.airbnb.epoxy.C
    public final void x(AbstractC3245w abstractC3245w, View view) {
    }

    @Override // com.airbnb.epoxy.C
    public final void G(AbstractC3245w abstractC3245w, View view, int i10) {
    }
}
