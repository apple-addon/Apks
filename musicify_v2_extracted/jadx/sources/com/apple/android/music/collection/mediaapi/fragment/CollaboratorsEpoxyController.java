package com.apple.android.music.collection.mediaapi.fragment;

import O4.C1812w;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.C3590f1;
import com.apple.android.music.C4189v0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import kotlin.Metadata;
import p338q8.M8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\b\u0006*\u0001\u001b\b\u0007\u0018\u0000 \u001e2\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0017\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;)V", "pageTitle", "", "buildTitleModel", "(Ljava/lang/String;)V", "socialProfile", "getButtonText", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "", "enableFollowButton", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "headerTitle", "data", "buildModels", "(Ljava/lang/String;Ljava/util/List;)V", "Landroid/content/Context;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "com/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b", "baseViewController", "Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CollaboratorsEpoxyController extends Typed2EpoxyController<String, List<? extends MediaEntity>> {
    public static final int $stable = 8;
    private static final String TAG = "CollaboratorsEpoxyController";
    private final b baseViewController;
    private final Context context;
    private final ManageCollabViewModel viewModel;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p297o7.E {
        public b(Context context) {
            super(context);
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0.a
        public final void o(int i10, CollectionItemView collectionItemView) {
            CollaboratorsEpoxyController.this.viewModel.postCollabEvent(8);
        }
    }

    public CollaboratorsEpoxyController(Context context, ManageCollabViewModel viewModel) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        this.context = context;
        this.viewModel = viewModel;
        this.baseViewController = new b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$10$lambda$9(CollaboratorsEpoxyController collaboratorsEpoxyController, com.apple.android.music.I i10, AbstractC3235l.a aVar, int i11) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        p338q8.X0 x10 = viewDataBinding instanceof p338q8.X0 ? (p338q8.X0) viewDataBinding : null;
        if (x10 != null) {
            x10.f71474X.setOnClickListener(new ViewOnClickListenerC3323u(collaboratorsEpoxyController, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$10$lambda$9$lambda$8$lambda$7(CollaboratorsEpoxyController collaboratorsEpoxyController, View view) {
        MediaEntity collaboratorItem = collaboratorsEpoxyController.viewModel.getCollaboratorItem();
        if (collaboratorItem != null) {
            collaboratorItem.getId();
        }
        collaboratorsEpoxyController.viewModel.postCollabEvent(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13(CollaboratorsEpoxyController collaboratorsEpoxyController, com.apple.android.music.I i10, AbstractC3235l.a aVar, int i11) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        p338q8.X0 x10 = viewDataBinding instanceof p338q8.X0 ? (p338q8.X0) viewDataBinding : null;
        if (x10 != null) {
            x10.f71474X.setOnClickListener(new D9.h(collaboratorsEpoxyController, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13$lambda$12$lambda$11(CollaboratorsEpoxyController collaboratorsEpoxyController, View view) {
        collaboratorsEpoxyController.viewModel.postCollabEvent(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$6$lambda$5$lambda$4(final MediaEntity mediaEntity, final CollaboratorsEpoxyController collaboratorsEpoxyController, C4189v0 c4189v0, AbstractC3235l.a aVar, int i10) {
        aVar.f37500a.f30564d.setOnClickListener(new ViewOnClickListenerC3326v(mediaEntity, 0));
        aVar.f37500a.f30564d.setOnLongClickListener(new X8.S(mediaEntity, collaboratorsEpoxyController, i10));
        ViewDataBinding viewDataBinding = aVar.f37500a;
        final M8 m10 = viewDataBinding instanceof M8 ? (M8) viewDataBinding : null;
        if (m10 != null) {
            m10.f70537Z.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CollaboratorsEpoxyController.buildModels$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(this.f39310a, mediaEntity, m10, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$6$lambda$5$lambda$4$lambda$0(MediaEntity mediaEntity, View view) {
        Attributes attributes = mediaEntity.getAttributes();
        if (attributes == null || attributes.isLightSocialProfile()) {
            return;
        }
        Bundle bundleB = F9.f.b(R.id.action_social_profile, "intent_destination_id");
        bundleB.putString("key_profile_id", mediaEntity.getId());
        bundleB.putString("titleOfPage", ((SocialProfile) mediaEntity).getTitle());
        M9.p pVar = M9.p.f12358a;
        kotlin.jvm.internal.l.d(view);
        pVar.getClass();
        C1812w c1812wF = M9.p.f(view, false);
        if (c1812wF != null) {
            M9.p.p(c1812wF, R.id.action_social_profile, bundleB, null, null, 12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildModels$lambda$6$lambda$5$lambda$4$lambda$1(MediaEntity mediaEntity, CollaboratorsEpoxyController collaboratorsEpoxyController, int i10, View view) {
        Attributes attributes = mediaEntity.getAttributes();
        if (attributes != null && attributes.isLightSocialProfile() && !collaboratorsEpoxyController.viewModel.getIsCollaboratorDetailPage()) {
            b bVar = collaboratorsEpoxyController.baseViewController;
            kotlin.jvm.internal.l.d(view);
            bVar.q(mediaEntity, view, i10, null);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(CollaboratorsEpoxyController collaboratorsEpoxyController, MediaEntity mediaEntity, M8 m10, View view) {
        collaboratorsEpoxyController.viewModel.actOnProfileButtonClick(mediaEntity);
        m10.f70537Z.setChecked(false);
    }

    private final void buildTitleModel(String pageTitle) {
        C3590f1 c3590f1 = new C3590f1();
        c3590f1.q("pageTitle:", pageTitle);
        c3590f1.t();
        c3590f1.f43098k = pageTitle;
        add(c3590f1);
    }

    private final boolean enableFollowButton(MediaEntity socialProfile) {
        Attributes attributes = socialProfile.getAttributes();
        if (this.viewModel.isSelfProfile(socialProfile.getId()) || attributes == null || attributes.isLightSocialProfile()) {
            return false;
        }
        return kotlin.jvm.internal.l.c(attributes.getFollowState(), SocialProfileStatus.PROFILE_NOT_FOLLOWING.toString()) || kotlin.jvm.internal.l.c(attributes.getFollowState(), SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.toString()) || kotlin.jvm.internal.l.c(attributes.getFollowState(), SocialProfileStatus.PROFILE_FOLLOWING.toString());
    }

    private final String getButtonText(Context context, MediaEntity socialProfile) {
        if (!this.viewModel.isSelfProfile(socialProfile.getId())) {
            Attributes attributes = socialProfile.getAttributes();
            String followState = attributes != null ? attributes.getFollowState() : null;
            if (kotlin.jvm.internal.l.c(followState, SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.toString())) {
                return context.getString(R.string.social_profile_state_follow_requested);
            }
            if (kotlin.jvm.internal.l.c(followState, SocialProfileStatus.PROFILE_NOT_FOLLOWING.toString())) {
                return context.getString(R.string.social_profile_state_not_following);
            }
            if (kotlin.jvm.internal.l.c(followState, SocialProfileStatus.PROFILE_FOLLOWING.toString())) {
                return context.getString(R.string.social_profile_state_following);
            }
        }
        return null;
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public void buildModels(String headerTitle, List<? extends MediaEntity> data) {
        Artwork artwork;
        if (headerTitle != null) {
            buildTitleModel(headerTitle);
        }
        if (data != null) {
            for (MediaEntity mediaEntity : data) {
                C4189v0 c4189v0 = new C4189v0();
                c4189v0.p(mediaEntity.getId());
                String title = mediaEntity.getTitle();
                c4189v0.t();
                c4189v0.l = title;
                String subtitle = ((SocialProfile) mediaEntity).getSubtitle();
                c4189v0.t();
                c4189v0.f51506x = subtitle;
                Boolean bool = Boolean.FALSE;
                c4189v0.t();
                c4189v0.f51498H = bool;
                Attributes attributes = mediaEntity.getAttributes();
                if (((attributes == null || (artwork = attributes.getArtwork()) == null) ? null : artwork.getUrl()) != null) {
                    String imageUrl = mediaEntity.getImageUrl();
                    c4189v0.t();
                    c4189v0.f51507y = imageUrl;
                }
                Attributes attributes2 = mediaEntity.getAttributes();
                String followState = attributes2 != null ? attributes2.getFollowState() : null;
                Boolean boolValueOf = Boolean.valueOf(kotlin.jvm.internal.l.c(followState, SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.toString()) || kotlin.jvm.internal.l.c(followState, SocialProfileStatus.PROFILE_FOLLOWING.toString()));
                c4189v0.t();
                c4189v0.f51503U = boolValueOf;
                String buttonText = getButtonText(this.context, mediaEntity);
                c4189v0.t();
                c4189v0.f51502T = buttonText;
                Boolean boolValueOf2 = Boolean.valueOf(enableFollowButton(mediaEntity));
                c4189v0.t();
                c4189v0.f51499L = boolValueOf2;
                C3332x c3332x = new C3332x(mediaEntity, this);
                c4189v0.t();
                c4189v0.f51505k = c3332x;
                add(c4189v0);
            }
        }
        if (this.viewModel.getIsCollaboratorDetailPage()) {
            this.viewModel.isHost();
            this.viewModel.isSelfProfile();
            if (!this.viewModel.isHost()) {
                if (this.viewModel.isSelfProfile()) {
                    com.apple.android.music.I i10 = new com.apple.android.music.I();
                    i10.p("ResetCollabButton");
                    String string = this.context.getString(R.string.remove_collaborator_self);
                    i10.t();
                    i10.l = string;
                    int dimension = (int) this.context.getResources().getDimension(R.dimen.padding_20);
                    i10.t();
                    i10.f38018x = dimension;
                    int dimension2 = (int) this.context.getResources().getDimension(R.dimen.padding_20);
                    i10.t();
                    i10.f38019y = dimension2;
                    C2.c cVar = new C2.c(this, 7);
                    i10.t();
                    i10.f38017k = cVar;
                    add(i10);
                    return;
                }
                return;
            }
            if (this.viewModel.isSelfProfile()) {
                return;
            }
            com.apple.android.music.I i11 = new com.apple.android.music.I();
            i11.p("ResetCollabButton");
            String string2 = this.context.getString(R.string.remove_collaborator_host);
            i11.t();
            i11.l = string2;
            int dimension3 = (int) this.context.getResources().getDimension(R.dimen.padding_20);
            i11.t();
            i11.f38018x = dimension3;
            int dimension4 = (int) this.context.getResources().getDimension(R.dimen.padding_20);
            i11.t();
            i11.f38019y = dimension4;
            int dimension5 = (int) this.context.getResources().getDimension(R.dimen.larger_margin);
            i11.t();
            i11.f38016H = dimension5;
            C2.b bVar = new C2.b(this, 5);
            i11.t();
            i11.f38017k = bVar;
            add(i11);
        }
    }
}
