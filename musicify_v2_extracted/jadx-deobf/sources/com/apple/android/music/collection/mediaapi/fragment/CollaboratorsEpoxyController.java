package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.C10568I;
import com.apple.android.music.C12376f1;
import com.apple.android.music.C15602v0;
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
import kotlin.jvm.internal.C19981l;
import p046C2.C0476b;
import p046C2.C0477c;
import p075D9.ViewOnClickListenerC0831h;
import p118F9.C1360f;
import p262M9.C3671p;
import p298O4.C4390w;
import p485X8.ViewOnLongClickListenerC7702S;
import p792o7.C21062E;
import p829q8.AbstractC22082M8;
import p829q8.AbstractC22260X0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\b\u0006*\u0001\u001b\b\u0007\u0018\u0000 \u001e2\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0017\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;)V", "pageTitle", "", "buildTitleModel", "(Ljava/lang/String;)V", "socialProfile", "getButtonText", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "", "enableFollowButton", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "headerTitle", "data", "buildModels", "(Ljava/lang/String;Ljava/util/List;)V", "Landroid/content/Context;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "com/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b", "baseViewController", "Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CollaboratorsEpoxyController extends Typed2EpoxyController<String, List<? extends MediaEntity>> {
    public static final int $stable = 8;
    private static final String TAG = "CollaboratorsEpoxyController";
    private final C10797b baseViewController;
    private final Context context;
    private final ManageCollabViewModel viewModel;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10797b extends C21062E {
        public C10797b(Context context) {
            super(context);
        }

        @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: o */
        public final void mo15473o(int i10, CollectionItemView collectionItemView) {
            CollaboratorsEpoxyController.this.viewModel.postCollabEvent(8);
        }
    }

    public CollaboratorsEpoxyController(Context context, ManageCollabViewModel viewModel) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(viewModel, "viewModel");
        this.context = context;
        this.viewModel = viewModel;
        this.baseViewController = new C10797b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$10$lambda$9(CollaboratorsEpoxyController collaboratorsEpoxyController, C10568I c10568i, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22260X0 abstractC22260X0 = viewDataBinding instanceof AbstractC22260X0 ? (AbstractC22260X0) viewDataBinding : null;
        if (abstractC22260X0 != null) {
            abstractC22260X0.f73182X.setOnClickListener(new ViewOnClickListenerC11026u(collaboratorsEpoxyController, 0));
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
    public static final void buildModels$lambda$14$lambda$13(CollaboratorsEpoxyController collaboratorsEpoxyController, C10568I c10568i, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22260X0 abstractC22260X0 = viewDataBinding instanceof AbstractC22260X0 ? (AbstractC22260X0) viewDataBinding : null;
        if (abstractC22260X0 != null) {
            abstractC22260X0.f73182X.setOnClickListener(new ViewOnClickListenerC0831h(collaboratorsEpoxyController, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13$lambda$12$lambda$11(CollaboratorsEpoxyController collaboratorsEpoxyController, View view) {
        collaboratorsEpoxyController.viewModel.postCollabEvent(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$6$lambda$5$lambda$4(final MediaEntity mediaEntity, final CollaboratorsEpoxyController collaboratorsEpoxyController, C15602v0 c15602v0, AbstractC10432l.a aVar, int i10) {
        aVar.f38088a.f31017d.setOnClickListener(new ViewOnClickListenerC11029v(mediaEntity, 0));
        aVar.f38088a.f31017d.setOnLongClickListener(new ViewOnLongClickListenerC7702S(mediaEntity, collaboratorsEpoxyController, i10));
        ViewDataBinding viewDataBinding = aVar.f38088a;
        final AbstractC22082M8 abstractC22082M8 = viewDataBinding instanceof AbstractC22082M8 ? (AbstractC22082M8) viewDataBinding : null;
        if (abstractC22082M8 != null) {
            abstractC22082M8.f72245Z.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CollaboratorsEpoxyController.buildModels$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(this.f40488a, mediaEntity, abstractC22082M8, view);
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
        Bundle bundleM2287b = C1360f.m2287b(R.id.action_social_profile, "intent_destination_id");
        bundleM2287b.putString("key_profile_id", mediaEntity.getId());
        bundleM2287b.putString("titleOfPage", ((SocialProfile) mediaEntity).getTitle());
        C3671p c3671p = C3671p.f12510a;
        C19981l.m26522d(view);
        c3671p.getClass();
        C4390w c4390wM5689f = C3671p.m5689f(view, false);
        if (c4390wM5689f != null) {
            C3671p.m5699p(c4390wM5689f, R.id.action_social_profile, bundleM2287b, null, null, 12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildModels$lambda$6$lambda$5$lambda$4$lambda$1(MediaEntity mediaEntity, CollaboratorsEpoxyController collaboratorsEpoxyController, int i10, View view) {
        Attributes attributes = mediaEntity.getAttributes();
        if (attributes != null && attributes.isLightSocialProfile() && !collaboratorsEpoxyController.viewModel.getIsCollaboratorDetailPage()) {
            C10797b c10797b = collaboratorsEpoxyController.baseViewController;
            C19981l.m26522d(view);
            c10797b.mo2721q(mediaEntity, view, i10, null);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(CollaboratorsEpoxyController collaboratorsEpoxyController, MediaEntity mediaEntity, AbstractC22082M8 abstractC22082M8, View view) {
        collaboratorsEpoxyController.viewModel.actOnProfileButtonClick(mediaEntity);
        abstractC22082M8.f72245Z.setChecked(false);
    }

    private final void buildTitleModel(String pageTitle) {
        C12376f1 c12376f1 = new C12376f1();
        c12376f1.m14989q("pageTitle:", pageTitle);
        c12376f1.m14991t();
        c12376f1.f44311k = pageTitle;
        add(c12376f1);
    }

    private final boolean enableFollowButton(MediaEntity socialProfile) {
        Attributes attributes = socialProfile.getAttributes();
        if (this.viewModel.isSelfProfile(socialProfile.getId()) || attributes == null || attributes.isLightSocialProfile()) {
            return false;
        }
        return C19981l.m26521c(attributes.getFollowState(), SocialProfileStatus.PROFILE_NOT_FOLLOWING.toString()) || C19981l.m26521c(attributes.getFollowState(), SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.toString()) || C19981l.m26521c(attributes.getFollowState(), SocialProfileStatus.PROFILE_FOLLOWING.toString());
    }

    private final String getButtonText(Context context, MediaEntity socialProfile) {
        if (!this.viewModel.isSelfProfile(socialProfile.getId())) {
            Attributes attributes = socialProfile.getAttributes();
            String followState = attributes != null ? attributes.getFollowState() : null;
            if (C19981l.m26521c(followState, SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.toString())) {
                return context.getString(R.string.social_profile_state_follow_requested);
            }
            if (C19981l.m26521c(followState, SocialProfileStatus.PROFILE_NOT_FOLLOWING.toString())) {
                return context.getString(R.string.social_profile_state_not_following);
            }
            if (C19981l.m26521c(followState, SocialProfileStatus.PROFILE_FOLLOWING.toString())) {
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
                C15602v0 c15602v0 = new C15602v0();
                c15602v0.m14988p(mediaEntity.getId());
                String title = mediaEntity.getTitle();
                c15602v0.m14991t();
                c15602v0.f52890l = title;
                String subtitle = ((SocialProfile) mediaEntity).getSubtitle();
                c15602v0.m14991t();
                c15602v0.f52891x = subtitle;
                Boolean bool = Boolean.FALSE;
                c15602v0.m14991t();
                c15602v0.f52882H = bool;
                Attributes attributes = mediaEntity.getAttributes();
                if (((attributes == null || (artwork = attributes.getArtwork()) == null) ? null : artwork.getUrl()) != null) {
                    String imageUrl = mediaEntity.getImageUrl();
                    c15602v0.m14991t();
                    c15602v0.f52892y = imageUrl;
                }
                Attributes attributes2 = mediaEntity.getAttributes();
                String followState = attributes2 != null ? attributes2.getFollowState() : null;
                Boolean boolValueOf = Boolean.valueOf(C19981l.m26521c(followState, SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.toString()) || C19981l.m26521c(followState, SocialProfileStatus.PROFILE_FOLLOWING.toString()));
                c15602v0.m14991t();
                c15602v0.f52887U = boolValueOf;
                String buttonText = getButtonText(this.context, mediaEntity);
                c15602v0.m14991t();
                c15602v0.f52886T = buttonText;
                Boolean boolValueOf2 = Boolean.valueOf(enableFollowButton(mediaEntity));
                c15602v0.m14991t();
                c15602v0.f52883L = boolValueOf2;
                C11035x c11035x = new C11035x(mediaEntity, this);
                c15602v0.m14991t();
                c15602v0.f52889k = c11035x;
                add(c15602v0);
            }
        }
        if (this.viewModel.getIsCollaboratorDetailPage()) {
            this.viewModel.isHost();
            this.viewModel.isSelfProfile();
            if (!this.viewModel.isHost()) {
                if (this.viewModel.isSelfProfile()) {
                    C10568I c10568i = new C10568I();
                    c10568i.m14988p("ResetCollabButton");
                    String string = this.context.getString(R.string.remove_collaborator_self);
                    c10568i.m14991t();
                    c10568i.f38629l = string;
                    int dimension = (int) this.context.getResources().getDimension(R.dimen.padding_20);
                    c10568i.m14991t();
                    c10568i.f38630x = dimension;
                    int dimension2 = (int) this.context.getResources().getDimension(R.dimen.padding_20);
                    c10568i.m14991t();
                    c10568i.f38631y = dimension2;
                    C0477c c0477c = new C0477c(this, 7);
                    c10568i.m14991t();
                    c10568i.f38628k = c0477c;
                    add(c10568i);
                    return;
                }
                return;
            }
            if (this.viewModel.isSelfProfile()) {
                return;
            }
            C10568I c10568i2 = new C10568I();
            c10568i2.m14988p("ResetCollabButton");
            String string2 = this.context.getString(R.string.remove_collaborator_host);
            c10568i2.m14991t();
            c10568i2.f38629l = string2;
            int dimension3 = (int) this.context.getResources().getDimension(R.dimen.padding_20);
            c10568i2.m14991t();
            c10568i2.f38630x = dimension3;
            int dimension4 = (int) this.context.getResources().getDimension(R.dimen.padding_20);
            c10568i2.m14991t();
            c10568i2.f38631y = dimension4;
            int dimension5 = (int) this.context.getResources().getDimension(R.dimen.larger_margin);
            c10568i2.m14991t();
            c10568i2.f38627H = dimension5;
            C0476b c0476b = new C0476b(this, 5);
            c10568i2.m14991t();
            c10568i2.f38628k = c0476b;
            add(c10568i2);
        }
    }
}
