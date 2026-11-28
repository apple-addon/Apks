package com.apple.android.music.collection.mediaapi.fragment;

import C3.C0993k;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.ProgressBar;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.C3241s;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.C3614k1;
import com.apple.android.music.C4189v0;
import com.apple.android.music.InterfaceC4085u0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import p338q8.M8;
import p338q8.M9;
import p338q8.Pd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0007\u0018\u0000 42\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00015B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u0013J!\u0010 \u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010#\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u0014¢\u0006\u0004\b#\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010/R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r01008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/model/Playlist;", "Lr9/c;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "viewModel", "Landroidx/lifecycle/C;", "owner", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroidx/lifecycle/C;)V", "collabResponse", "", "getSubtext", "(Lr9/c;)Ljava/lang/String;", "playlistCollectionItemView", "", "showShareLink", "(Lcom/apple/android/music/model/Playlist;)Z", "", "collaborationInviteExpiry", "", "getDaysUntilExpiration", "(Ljava/lang/Long;)I", "Landroid/text/SpannableString;", "getExpiryString", "(Lcom/apple/android/music/model/Playlist;)Landroid/text/SpannableString;", "getExpiryStringWithResetLink", Relationship.PLAYLIST_RELATIONSHIP_KEY, "isInviteExpired", "", "buildModels", "(Lcom/apple/android/music/model/Playlist;Lr9/c;)V", "position", "putBackSwipedItem", "(I)V", "modelId", "(J)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "getViewModel", "()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "Landroidx/lifecycle/C;", "getOwner", "()Landroidx/lifecycle/C;", "Landroidx/lifecycle/MutableLiveData;", "", "headerLiveImageUrls", "Landroidx/lifecycle/MutableLiveData;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ManageCollabEpoxyController extends Typed2EpoxyController<Playlist, p359r9.c> {
    public static final int $stable = 8;
    private static final String TAG = "ManageCollabEpoxyController";
    private final Context context;
    private final MutableLiveData<String[]> headerLiveImageUrls;
    private final androidx.lifecycle.C owner;
    private final ManageCollabViewModel viewModel;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ClickableSpan {
        public b() {
        }

        @Override // android.text.style.ClickableSpan
        public final void onClick(View widget) {
            kotlin.jvm.internal.l.g(widget, "widget");
            ViewParent parent = widget.getParent();
            kotlin.jvm.internal.l.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ProgressBar progressBar = (ProgressBar) ((ViewGroup) parent).findViewById(R.id.link_expiry_loader);
            progressBar.setVisibility(0);
            ManageCollabEpoxyController.this.getViewModel().resetCollabLinkAndShowShareLink();
            progressBar.setVisibility(8);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint ds) {
            kotlin.jvm.internal.l.g(ds, "ds");
            ds.setUnderlineText(false);
            ds.setColor(ManageCollabEpoxyController.this.getContext().getColor(R.color.key_color));
        }
    }

    public ManageCollabEpoxyController(Context context, ManageCollabViewModel viewModel, androidx.lifecycle.C owner) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        kotlin.jvm.internal.l.g(owner, "owner");
        this.context = context;
        this.viewModel = viewModel;
        this.owner = owner;
        this.headerLiveImageUrls = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$20$lambda$19$lambda$18$lambda$17(final ManageCollabEpoxyController manageCollabEpoxyController, final MediaEntity mediaEntity, final InterfaceC4085u0 interfaceC4085u0, C4189v0 c4189v0, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        M8 m10 = viewDataBinding instanceof M8 ? (M8) viewDataBinding : null;
        if (m10 != null) {
            m10.f70535X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ManageCollabEpoxyController.buildModels$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$12(this.f38770a, mediaEntity, interfaceC4085u0, view);
                }
            });
            m10.f70536Y.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.M
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ManageCollabEpoxyController.buildModels$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(this.f38779a, mediaEntity, interfaceC4085u0, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$12(ManageCollabEpoxyController manageCollabEpoxyController, MediaEntity mediaEntity, InterfaceC4085u0 interfaceC4085u0, View view) {
        p144gc.d dVarD = p144gc.d.d();
        Context context = manageCollabEpoxyController.context;
        dVarD.getClass();
        if (!p144gc.d.f(context)) {
            manageCollabEpoxyController.viewModel.postCollabEvent(11);
            return;
        }
        String id2 = mediaEntity.getId();
        if (id2 != null) {
            manageCollabEpoxyController.viewModel.getActOnRequestList().add(new Pair<>(id2, Boolean.TRUE));
            manageCollabEpoxyController.viewModel.actOnCollabRequest(id2, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(ManageCollabEpoxyController manageCollabEpoxyController, MediaEntity mediaEntity, InterfaceC4085u0 interfaceC4085u0, View view) {
        p144gc.d dVarD = p144gc.d.d();
        Context context = manageCollabEpoxyController.context;
        dVarD.getClass();
        if (!p144gc.d.f(context)) {
            manageCollabEpoxyController.viewModel.postCollabEvent(11);
            return;
        }
        String id2 = mediaEntity.getId();
        if (id2 != null) {
            manageCollabEpoxyController.viewModel.getActOnRequestList().add(new Pair<>(id2, Boolean.FALSE));
            manageCollabEpoxyController.viewModel.actOnCollabRequest(id2, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$25$lambda$24$lambda$23(final ManageCollabEpoxyController manageCollabEpoxyController, final MediaEntity mediaEntity, C4189v0 c4189v0, AbstractC3235l.a aVar, int i10) {
        aVar.f37500a.f30564d.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.N
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManageCollabEpoxyController.buildModels$lambda$25$lambda$24$lambda$23$lambda$22(this.f38799a, mediaEntity, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$25$lambda$24$lambda$23$lambda$22(ManageCollabEpoxyController manageCollabEpoxyController, MediaEntity mediaEntity, View view) {
        manageCollabEpoxyController.viewModel.onCollaboratorSelected((SocialProfile) mediaEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$35$lambda$32(final ManageCollabEpoxyController manageCollabEpoxyController, C3614k1 c3614k1, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        Pd pd2 = viewDataBinding instanceof Pd ? (Pd) viewDataBinding : null;
        if (pd2 != null) {
            pd2.f70846Z.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.S
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    ManageCollabEpoxyController.buildModels$lambda$35$lambda$32$lambda$31$lambda$30(this.f38994a, compoundButton, z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$35$lambda$32$lambda$31$lambda$30(ManageCollabEpoxyController manageCollabEpoxyController, CompoundButton buttonView, boolean z10) {
        kotlin.jvm.internal.l.g(buttonView, "buttonView");
        p144gc.d dVarD = p144gc.d.d();
        Context context = manageCollabEpoxyController.context;
        dVarD.getClass();
        if (p144gc.d.f(context)) {
            buttonView.setEnabled(false);
            manageCollabEpoxyController.viewModel.changeInvitationType(!z10).G(new Ba.a0(buttonView, 3));
        } else {
            manageCollabEpoxyController.viewModel.postCollabEvent(11);
            buttonView.setChecked(!z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildModels$lambda$35$lambda$32$lambda$31$lambda$30$lambda$29(CompoundButton compoundButton, Throwable th2) {
        new Handler(Looper.getMainLooper()).post(new K(compoundButton, 0));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$35$lambda$34(C3614k1 c3614k1, AbstractC3235l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        Pd pd2 = viewDataBinding instanceof Pd ? (Pd) viewDataBinding : null;
        if (pd2 != null) {
            pd2.f70846Z.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4(Playlist playlist, ManageCollabEpoxyController manageCollabEpoxyController, com.apple.android.music.A0 a10, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        M9 m10 = viewDataBinding instanceof M9 ? (M9) viewDataBinding : null;
        if (m10 != null) {
            m10.f70553a0.setMovementMethod(LinkMovementMethod.getInstance());
            m10.f70551Y.setOnClickListener(new O(manageCollabEpoxyController, 0));
            m10.f70552Z.setOnClickListener(new P(manageCollabEpoxyController, 0));
            m10.g0(manageCollabEpoxyController.owner);
            com.apple.android.music.common.N.INSTANCE.w(new DelegatingCollectionItemView(playlist, manageCollabEpoxyController.headerLiveImageUrls, true));
        }
        playlist.getCollaborationInviteUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4$lambda$3$lambda$1(ManageCollabEpoxyController manageCollabEpoxyController, View view) {
        manageCollabEpoxyController.viewModel.showQRCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4$lambda$3$lambda$2(ManageCollabEpoxyController manageCollabEpoxyController, View view) {
        manageCollabEpoxyController.viewModel.showShareLink();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$9$lambda$8(ManageCollabEpoxyController manageCollabEpoxyController, com.apple.android.music.n1 n1Var, AbstractC3235l.a aVar, int i10) {
        aVar.f37500a.f30564d.setOnClickListener(new Q(manageCollabEpoxyController, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$9$lambda$8$lambda$7(ManageCollabEpoxyController manageCollabEpoxyController, View view) {
        p144gc.d dVarD = p144gc.d.d();
        Context context = manageCollabEpoxyController.context;
        dVarD.getClass();
        if (!p144gc.d.f(context)) {
            manageCollabEpoxyController.viewModel.postCollabEvent(11);
        } else if (manageCollabEpoxyController.viewModel.isHost()) {
            manageCollabEpoxyController.viewModel.postCollabEvent(6);
        } else {
            manageCollabEpoxyController.viewModel.postCollabEvent(4);
        }
    }

    private final int getDaysUntilExpiration(Long collaborationInviteExpiry) {
        if (collaborationInviteExpiry == null) {
            return 0;
        }
        long jLongValue = collaborationInviteExpiry.longValue() * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        if (jLongValue > System.currentTimeMillis()) {
            return com.apple.android.music.utils.O0.a(jLongValue);
        }
        return 0;
    }

    private final SpannableString getExpiryString(Playlist playlistCollectionItemView) {
        if (isInviteExpired(playlistCollectionItemView)) {
            return new SpannableString(this.context.getResources().getString(R.string.collab_link_expiry_expired));
        }
        int daysUntilExpiration = getDaysUntilExpiration(Long.valueOf(playlistCollectionItemView.getCollaborationInviteExpiry()));
        return new SpannableString(this.context.getResources().getQuantityString(R.plurals.collab_link_expiry, daysUntilExpiration, Integer.valueOf(daysUntilExpiration)));
    }

    private final SpannableString getExpiryStringWithResetLink(Playlist playlistCollectionItemView) {
        SpannableString expiryString = getExpiryString(playlistCollectionItemView);
        String string = this.context.getString(R.string.reset_collaboration_link);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        String string2 = isInviteExpired(playlistCollectionItemView) ? this.context.getString(R.string.reset_collaboration_subtext_expired, string) : this.context.getString(R.string.reset_collaboration_subtext_replace, string);
        kotlin.jvm.internal.l.d(string2);
        SpannableString spannableString = new SpannableString(((Object) expiryString) + " " + string2);
        String string3 = this.context.getString(R.string.reset_collaboration_link);
        kotlin.jvm.internal.l.f(string3, "getString(...)");
        int iO = Gj.A.O(spannableString, string3, 0, false, 6);
        spannableString.setSpan(new b(), iO, this.context.getString(R.string.reset_collaboration_link).length() + iO, 33);
        return spannableString;
    }

    private final String getSubtext(p359r9.c collabResponse) {
        if (collabResponse == null) {
            return null;
        }
        ArrayList arrayList = collabResponse.f74876a;
        int size = arrayList != null ? arrayList.size() : 0;
        ArrayList arrayList2 = collabResponse.f74877b;
        int size2 = arrayList2 != null ? arrayList2.size() : 0;
        int iContainerCollaboratorStatus = this.viewModel.getPlaylistCollectionItemView().containerCollaboratorStatus();
        if (iContainerCollaboratorStatus == B6.a.PendingApproval.a()) {
            return this.context.getResources().getQuantityString(R.plurals.subtext_pending_invitee, size, Integer.valueOf(size));
        }
        if (iContainerCollaboratorStatus == B6.a.ActiveCollaborator.a()) {
            return this.context.getResources().getString(R.string.subtext_host_and_collaborators, Integer.valueOf(size));
        }
        if (iContainerCollaboratorStatus != B6.a.Host.a() || size == 0) {
            return null;
        }
        if (size != 1) {
            return size2 > 0 ? this.context.getString(R.string.subtext_host_pending_and_collaborators, Integer.valueOf(size), Integer.valueOf(size2)) : this.context.getString(R.string.subtext_host_and_collaborators, Integer.valueOf(size));
        }
        if (size2 > 0) {
            return this.context.getString(R.string.subtext_host_and_pending_only, Integer.valueOf(size2));
        }
        return null;
    }

    private final boolean isInviteExpired(Playlist playlist) {
        return getDaysUntilExpiration(Long.valueOf(playlist.getCollaborationInviteExpiry())) <= 0;
    }

    private final boolean showShareLink(Playlist playlistCollectionItemView) {
        return this.viewModel.isHost() || playlistCollectionItemView.getCollaborationInviteType() == p339q9.m.AnyoneWithLink.a();
    }

    public final Context getContext() {
        return this.context;
    }

    public final androidx.lifecycle.C getOwner() {
        return this.owner;
    }

    public final ManageCollabViewModel getViewModel() {
        return this.viewModel;
    }

    public final void putBackSwipedItem(int position) {
        int i10 = getAdapter().l;
        if (isBuildingModels()) {
            return;
        }
        notifyModelChanged(position);
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public void buildModels(Playlist playlistCollectionItemView, p359r9.c collabResponse) {
        Artwork artwork;
        ArrayList arrayList;
        Artwork artwork2;
        kotlin.jvm.internal.l.g(playlistCollectionItemView, "playlistCollectionItemView");
        com.apple.android.music.A0 a10 = new com.apple.android.music.A0();
        a10.p("artwork");
        a10.t();
        a10.f37846y = 4;
        String cloudId = playlistCollectionItemView.getCloudId();
        a10.t();
        a10.f37840H = cloudId;
        String title = playlistCollectionItemView.getTitle();
        a10.t();
        a10.f37845x = title;
        MutableLiveData<String[]> mutableLiveData = this.headerLiveImageUrls;
        a10.t();
        a10.l = mutableLiveData;
        if (this.viewModel.isHost()) {
            SpannableString expiryStringWithResetLink = getExpiryStringWithResetLink(playlistCollectionItemView);
            a10.t();
            a10.f37841L = expiryStringWithResetLink;
        } else if (showShareLink(playlistCollectionItemView)) {
            SpannableString expiryString = getExpiryString(playlistCollectionItemView);
            a10.t();
            a10.f37841L = expiryString;
        } else {
            a10.t();
            a10.f37841L = null;
        }
        String collaborationInviteUrl = playlistCollectionItemView.getCollaborationInviteUrl();
        Boolean boolValueOf = Boolean.valueOf((collaborationInviteUrl == null || collaborationInviteUrl.length() == 0 || isInviteExpired(playlistCollectionItemView)) ? false : true);
        a10.t();
        a10.f37842M = boolValueOf;
        Boolean boolValueOf2 = Boolean.valueOf(showShareLink(playlistCollectionItemView));
        a10.t();
        a10.f37843Q = boolValueOf2;
        String imageUrl = playlistCollectionItemView.getImageUrl();
        if (imageUrl != null) {
            this.headerLiveImageUrls.setValue(new String[]{imageUrl});
        }
        J4.M m10 = new J4.M(playlistCollectionItemView, 1, this);
        a10.t();
        a10.f37844k = m10;
        add(a10);
        AbstractC3245w<?> v9 = new com.apple.android.music.V();
        v9.p("header_divider");
        add(v9);
        ArrayList arrayList2 = collabResponse != null ? collabResponse.f74876a : null;
        com.apple.android.music.n1 n1Var = new com.apple.android.music.n1();
        n1Var.p("collabHeader");
        String string = this.context.getString(R.string.collaboration);
        n1Var.t();
        n1Var.l = string;
        if (this.viewModel.isHost()) {
            String string2 = this.context.getString(R.string.collaboration_end);
            n1Var.t();
            n1Var.f45555y = string2;
        } else if (this.viewModel.isSelfProfile()) {
            String string3 = this.context.getString(R.string.collaboration_leave);
            n1Var.t();
            n1Var.f45555y = string3;
        }
        String subtext = getSubtext(collabResponse);
        n1Var.t();
        n1Var.f45554x = subtext;
        J4.L0 l10 = new J4.L0(this);
        n1Var.t();
        n1Var.f45553k = l10;
        add(n1Var);
        if (this.viewModel.isHost() && collabResponse != null && (arrayList = collabResponse.f74877b) != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            for (Object obj : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                final MediaEntity mediaEntity = (MediaEntity) obj;
                final C4189v0 c4189v0 = new C4189v0();
                c4189v0.p(mediaEntity.getId());
                String title2 = mediaEntity.getTitle();
                c4189v0.t();
                c4189v0.l = title2;
                String string4 = this.context.getString(R.string.pending_collaborator_subtext);
                c4189v0.t();
                c4189v0.f51506x = string4;
                Boolean bool = Boolean.TRUE;
                c4189v0.t();
                c4189v0.f51498H = bool;
                Boolean boolValueOf3 = Boolean.valueOf(i10 != size + (-1));
                c4189v0.t();
                c4189v0.f51500M = boolValueOf3;
                Attributes attributes = mediaEntity.getAttributes();
                if (((attributes == null || (artwork2 = attributes.getArtwork()) == null) ? null : artwork2.getUrl()) != null) {
                    String imageUrl2 = mediaEntity.getImageUrl();
                    c4189v0.t();
                    c4189v0.f51507y = imageUrl2;
                }
                com.airbnb.epoxy.b0<C4189v0, AbstractC3235l.a> b0Var = new com.airbnb.epoxy.b0() { // from class: com.apple.android.music.collection.mediaapi.fragment.T
                    @Override // com.airbnb.epoxy.b0
                    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj2, int i12) {
                        ManageCollabEpoxyController.buildModels$lambda$20$lambda$19$lambda$18$lambda$17(this.f39030a, mediaEntity, c4189v0, (C4189v0) abstractC3245w, (AbstractC3235l.a) obj2, i12);
                    }
                };
                c4189v0.t();
                c4189v0.f51505k = b0Var;
                add(c4189v0);
                i10 = i11;
            }
        }
        int size2 = arrayList2 != null ? arrayList2.size() : 0;
        if (size2 > 0) {
            AbstractC3245w<?> v10 = new com.apple.android.music.V();
            v10.p("pending_header_divider");
            add(v10);
        }
        if (arrayList2 != null) {
            int i12 = 0;
            for (Object obj2 : arrayList2) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                MediaEntity mediaEntity2 = (MediaEntity) obj2;
                C4189v0 c4189v1 = new C4189v0();
                c4189v1.p(mediaEntity2.getId());
                c4189v1.t();
                c4189v1.f51504V = i12;
                Meta meta = mediaEntity2.getMeta();
                if (kotlin.jvm.internal.l.c(meta != null ? meta.getRole() : null, "Host")) {
                    String string5 = this.context.getString(R.string.manage_collab_owner);
                    kotlin.jvm.internal.l.f(string5, "getString(...)");
                    String str = String.format(string5, Arrays.copyOf(new Object[]{mediaEntity2.getTitle()}, 1));
                    c4189v1.t();
                    c4189v1.l = str;
                } else {
                    String title3 = mediaEntity2.getTitle();
                    c4189v1.t();
                    c4189v1.l = title3;
                }
                String subtitle = ((SocialProfile) mediaEntity2).getSubtitle();
                c4189v1.t();
                c4189v1.f51506x = subtitle;
                Boolean bool2 = Boolean.FALSE;
                c4189v1.t();
                c4189v1.f51498H = bool2;
                String id2 = mediaEntity2.getId();
                c4189v1.t();
                c4189v1.f51501Q = id2;
                Boolean boolValueOf4 = Boolean.valueOf(i12 != size2 + (-1));
                c4189v1.t();
                c4189v1.f51500M = boolValueOf4;
                Attributes attributes2 = mediaEntity2.getAttributes();
                if (((attributes2 == null || (artwork = attributes2.getArtwork()) == null) ? null : artwork.getUrl()) != null) {
                    String imageUrl3 = mediaEntity2.getImageUrl();
                    c4189v1.t();
                    c4189v1.f51507y = imageUrl3;
                }
                J4.P p8 = new J4.P(this, mediaEntity2);
                c4189v1.t();
                c4189v1.f51505k = p8;
                add(c4189v1);
                i12 = i13;
            }
        }
        if (this.viewModel.isHost()) {
            AbstractC3245w<?> v11 = new com.apple.android.music.V();
            v11.p("switch_divider");
            add(v11);
            com.apple.android.music.B0 b10 = new com.apple.android.music.B0();
            b10.p("sharing_options_divider");
            String string6 = this.context.getString(R.string.sharing_options);
            b10.t();
            b10.f37901k = string6;
            add(b10);
            C3614k1 c3614k1 = new C3614k1();
            c3614k1.p("approve_collab_switch");
            boolean z10 = playlistCollectionItemView.getCollaborationInviteType() == p339q9.m.InviteOnly.a();
            playlistCollectionItemView.getCollaborationInviteType();
            Boolean boolValueOf5 = Boolean.valueOf(z10);
            c3614k1.t();
            c3614k1.f43602H = boolValueOf5;
            String string7 = this.context.getString(R.string.approve_collaborators);
            c3614k1.t();
            c3614k1.f43606x = string7;
            if (z10) {
                ArrayList arrayList3 = collabResponse != null ? collabResponse.f74877b : null;
                if (arrayList3 == null || arrayList3.isEmpty()) {
                    String string8 = this.context.getString(R.string.manage_collab_approve_collaborators_subtext_no_pending);
                    c3614k1.t();
                    c3614k1.f43607y = string8;
                } else {
                    String string9 = this.context.getString(R.string.manage_collab_approve_collaborators_subtext_with_pending);
                    c3614k1.t();
                    c3614k1.f43607y = string9;
                }
            } else {
                String string10 = this.context.getString(R.string.manage_collab_approve_collaborators_subtext_unchecked);
                c3614k1.t();
                c3614k1.f43607y = string10;
            }
            c3614k1.t();
            c3614k1.f43603L = true;
            I3.W w = new I3.W(this, 3);
            c3614k1.t();
            c3614k1.f43605k = w;
            C0993k c0993k = new C0993k();
            c3614k1.t();
            c3614k1.l = c0993k;
            add(c3614k1);
        }
    }

    public final void putBackSwipedItem(long modelId) {
        int i10 = getAdapter().l;
        if (isBuildingModels()) {
            return;
        }
        C3241s adapter = getAdapter();
        for (AbstractC3245w<?> abstractC3245w : getAdapter().f37534j.f37479f) {
            if (abstractC3245w.f37592a == modelId) {
                kotlin.jvm.internal.l.e(abstractC3245w, "null cannot be cast to non-null type com.apple.android.music.ListItemCollabInviteeBindingModel_");
                notifyModelChanged(adapter.I((C4189v0) abstractC3245w));
            }
        }
        abstractC3245w = null;
        kotlin.jvm.internal.l.e(abstractC3245w, "null cannot be cast to non-null type com.apple.android.music.ListItemCollabInviteeBindingModel_");
        notifyModelChanged(adapter.I((C4189v0) abstractC3245w));
    }
}
