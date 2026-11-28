package com.apple.android.music.collection.mediaapi.fragment;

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
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import bi.C10076o;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10451s;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.C10532A0;
import com.apple.android.music.C10546B0;
import com.apple.android.music.C10597V;
import com.apple.android.music.C12565k1;
import com.apple.android.music.C13381n1;
import com.apple.android.music.C15602v0;
import com.apple.android.music.InterfaceC15358u0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.C15513O0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p028B6.EnumC0244a;
import p032Ba.C0304a0;
import p047C3.C0532k;
import p149Gj.C1708A;
import p174I3.C2202W;
import p196J4.C2595L0;
import p196J4.C2599M;
import p196J4.C2614P;
import p658gc.C18715d;
import p829q8.AbstractC22082M8;
import p829q8.AbstractC22083M9;
import p829q8.AbstractC22138Pd;
import p830q9.EnumC22775m;
import p850r9.C22933c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0007\u0018\u0000 42\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00015B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u0013J!\u0010 \u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010#\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u0014¢\u0006\u0004\b#\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010/R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r01008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/model/Playlist;", "Lr9/c;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "viewModel", "Landroidx/lifecycle/C;", "owner", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroidx/lifecycle/C;)V", "collabResponse", "", "getSubtext", "(Lr9/c;)Ljava/lang/String;", "playlistCollectionItemView", "", "showShareLink", "(Lcom/apple/android/music/model/Playlist;)Z", "", "collaborationInviteExpiry", "", "getDaysUntilExpiration", "(Ljava/lang/Long;)I", "Landroid/text/SpannableString;", "getExpiryString", "(Lcom/apple/android/music/model/Playlist;)Landroid/text/SpannableString;", "getExpiryStringWithResetLink", Relationship.PLAYLIST_RELATIONSHIP_KEY, "isInviteExpired", "", "buildModels", "(Lcom/apple/android/music/model/Playlist;Lr9/c;)V", "position", "putBackSwipedItem", "(I)V", "modelId", "(J)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "getViewModel", "()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "Landroidx/lifecycle/C;", "getOwner", "()Landroidx/lifecycle/C;", "Landroidx/lifecycle/MutableLiveData;", "", "headerLiveImageUrls", "Landroidx/lifecycle/MutableLiveData;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ManageCollabEpoxyController extends Typed2EpoxyController<Playlist, C22933c> {
    public static final int $stable = 8;
    private static final String TAG = "ManageCollabEpoxyController";
    private final Context context;
    private final MutableLiveData<String[]> headerLiveImageUrls;
    private final InterfaceC9131C owner;
    private final ManageCollabViewModel viewModel;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10840b extends ClickableSpan {
        public C10840b() {
        }

        @Override // android.text.style.ClickableSpan
        public final void onClick(View widget) {
            C19981l.m26525g(widget, "widget");
            ViewParent parent = widget.getParent();
            C19981l.m26523e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ProgressBar progressBar = (ProgressBar) ((ViewGroup) parent).findViewById(R.id.link_expiry_loader);
            progressBar.setVisibility(0);
            ManageCollabEpoxyController.this.getViewModel().resetCollabLinkAndShowShareLink();
            progressBar.setVisibility(8);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint ds) {
            C19981l.m26525g(ds, "ds");
            ds.setUnderlineText(false);
            ds.setColor(ManageCollabEpoxyController.this.getContext().getColor(R.color.key_color));
        }
    }

    public ManageCollabEpoxyController(Context context, ManageCollabViewModel viewModel, InterfaceC9131C owner) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(viewModel, "viewModel");
        C19981l.m26525g(owner, "owner");
        this.context = context;
        this.viewModel = viewModel;
        this.owner = owner;
        this.headerLiveImageUrls = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$20$lambda$19$lambda$18$lambda$17(final ManageCollabEpoxyController manageCollabEpoxyController, final MediaEntity mediaEntity, final InterfaceC15358u0 interfaceC15358u0, C15602v0 c15602v0, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22082M8 abstractC22082M8 = viewDataBinding instanceof AbstractC22082M8 ? (AbstractC22082M8) viewDataBinding : null;
        if (abstractC22082M8 != null) {
            abstractC22082M8.f72243X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ManageCollabEpoxyController.m15481xd435bdc7(this.f39941a, mediaEntity, interfaceC15358u0, view);
                }
            });
            abstractC22082M8.f72244Y.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.M
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ManageCollabEpoxyController.m15482xd435bdca(this.f39950a, mediaEntity, interfaceC15358u0, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildModels$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$12 */
    public static final void m15481xd435bdc7(ManageCollabEpoxyController manageCollabEpoxyController, MediaEntity mediaEntity, InterfaceC15358u0 interfaceC15358u0, View view) {
        C18715d c18715dM24829d = C18715d.m24829d();
        Context context = manageCollabEpoxyController.context;
        c18715dM24829d.getClass();
        if (!C18715d.m24831f(context)) {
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
    /* JADX INFO: renamed from: buildModels$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15 */
    public static final void m15482xd435bdca(ManageCollabEpoxyController manageCollabEpoxyController, MediaEntity mediaEntity, InterfaceC15358u0 interfaceC15358u0, View view) {
        C18715d c18715dM24829d = C18715d.m24829d();
        Context context = manageCollabEpoxyController.context;
        c18715dM24829d.getClass();
        if (!C18715d.m24831f(context)) {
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
    public static final void buildModels$lambda$25$lambda$24$lambda$23(final ManageCollabEpoxyController manageCollabEpoxyController, final MediaEntity mediaEntity, C15602v0 c15602v0, AbstractC10432l.a aVar, int i10) {
        aVar.f38088a.f31017d.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.N
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManageCollabEpoxyController.buildModels$lambda$25$lambda$24$lambda$23$lambda$22(this.f39970a, mediaEntity, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$25$lambda$24$lambda$23$lambda$22(ManageCollabEpoxyController manageCollabEpoxyController, MediaEntity mediaEntity, View view) {
        manageCollabEpoxyController.viewModel.onCollaboratorSelected((SocialProfile) mediaEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$35$lambda$32(final ManageCollabEpoxyController manageCollabEpoxyController, C12565k1 c12565k1, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22138Pd abstractC22138Pd = viewDataBinding instanceof AbstractC22138Pd ? (AbstractC22138Pd) viewDataBinding : null;
        if (abstractC22138Pd != null) {
            abstractC22138Pd.f72554Z.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.S
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    ManageCollabEpoxyController.buildModels$lambda$35$lambda$32$lambda$31$lambda$30(this.f40169a, compoundButton, z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$35$lambda$32$lambda$31$lambda$30(ManageCollabEpoxyController manageCollabEpoxyController, CompoundButton buttonView, boolean z10) {
        C19981l.m26525g(buttonView, "buttonView");
        C18715d c18715dM24829d = C18715d.m24829d();
        Context context = manageCollabEpoxyController.context;
        c18715dM24829d.getClass();
        if (C18715d.m24831f(context)) {
            buttonView.setEnabled(false);
            manageCollabEpoxyController.viewModel.changeInvitationType(!z10).mo6129G(new C0304a0(buttonView, 3));
        } else {
            manageCollabEpoxyController.viewModel.postCollabEvent(11);
            buttonView.setChecked(!z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildModels$lambda$35$lambda$32$lambda$31$lambda$30$lambda$29(CompoundButton compoundButton, Throwable th2) {
        new Handler(Looper.getMainLooper()).post(new RunnableC10830K(compoundButton, 0));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$35$lambda$34(C12565k1 c12565k1, AbstractC10432l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22138Pd abstractC22138Pd = viewDataBinding instanceof AbstractC22138Pd ? (AbstractC22138Pd) viewDataBinding : null;
        if (abstractC22138Pd != null) {
            abstractC22138Pd.f72554Z.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4(Playlist playlist, ManageCollabEpoxyController manageCollabEpoxyController, C10532A0 c10532a0, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22083M9 abstractC22083M9 = viewDataBinding instanceof AbstractC22083M9 ? (AbstractC22083M9) viewDataBinding : null;
        if (abstractC22083M9 != null) {
            abstractC22083M9.f72261a0.setMovementMethod(LinkMovementMethod.getInstance());
            abstractC22083M9.f72259Y.setOnClickListener(new ViewOnClickListenerC10862O(manageCollabEpoxyController, 0));
            abstractC22083M9.f72260Z.setOnClickListener(new ViewOnClickListenerC10865P(manageCollabEpoxyController, 0));
            abstractC22083M9.mo11685g0(manageCollabEpoxyController.owner);
            EnumC11551N.INSTANCE.m15830w(new DelegatingCollectionItemView(playlist, manageCollabEpoxyController.headerLiveImageUrls, true));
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
    public static final void buildModels$lambda$9$lambda$8(ManageCollabEpoxyController manageCollabEpoxyController, C13381n1 c13381n1, AbstractC10432l.a aVar, int i10) {
        aVar.f38088a.f31017d.setOnClickListener(new ViewOnClickListenerC10918Q(manageCollabEpoxyController, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$9$lambda$8$lambda$7(ManageCollabEpoxyController manageCollabEpoxyController, View view) {
        C18715d c18715dM24829d = C18715d.m24829d();
        Context context = manageCollabEpoxyController.context;
        c18715dM24829d.getClass();
        if (!C18715d.m24831f(context)) {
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
            return C15513O0.m19372a(jLongValue);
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
        C19981l.m26524f(string, "getString(...)");
        String string2 = isInviteExpired(playlistCollectionItemView) ? this.context.getString(R.string.reset_collaboration_subtext_expired, string) : this.context.getString(R.string.reset_collaboration_subtext_replace, string);
        C19981l.m26522d(string2);
        SpannableString spannableString = new SpannableString(((Object) expiryString) + " " + string2);
        String string3 = this.context.getString(R.string.reset_collaboration_link);
        C19981l.m26524f(string3, "getString(...)");
        int iM2858O = C1708A.m2858O(spannableString, string3, 0, false, 6);
        spannableString.setSpan(new C10840b(), iM2858O, this.context.getString(R.string.reset_collaboration_link).length() + iM2858O, 33);
        return spannableString;
    }

    private final String getSubtext(C22933c collabResponse) {
        if (collabResponse == null) {
            return null;
        }
        ArrayList arrayList = collabResponse.f76598a;
        int size = arrayList != null ? arrayList.size() : 0;
        ArrayList arrayList2 = collabResponse.f76599b;
        int size2 = arrayList2 != null ? arrayList2.size() : 0;
        int iContainerCollaboratorStatus = this.viewModel.getPlaylistCollectionItemView().containerCollaboratorStatus();
        if (iContainerCollaboratorStatus == EnumC0244a.PendingApproval.m508a()) {
            return this.context.getResources().getQuantityString(R.plurals.subtext_pending_invitee, size, Integer.valueOf(size));
        }
        if (iContainerCollaboratorStatus == EnumC0244a.ActiveCollaborator.m508a()) {
            return this.context.getResources().getString(R.string.subtext_host_and_collaborators, Integer.valueOf(size));
        }
        if (iContainerCollaboratorStatus != EnumC0244a.Host.m508a() || size == 0) {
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
        return this.viewModel.isHost() || playlistCollectionItemView.getCollaborationInviteType() == EnumC22775m.AnyoneWithLink.m29114a();
    }

    public final Context getContext() {
        return this.context;
    }

    public final InterfaceC9131C getOwner() {
        return this.owner;
    }

    public final ManageCollabViewModel getViewModel() {
        return this.viewModel;
    }

    public final void putBackSwipedItem(int position) {
        int i10 = getAdapter().f38124l;
        if (isBuildingModels()) {
            return;
        }
        notifyModelChanged(position);
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public void buildModels(Playlist playlistCollectionItemView, C22933c collabResponse) {
        Artwork artwork;
        ArrayList arrayList;
        Artwork artwork2;
        C19981l.m26525g(playlistCollectionItemView, "playlistCollectionItemView");
        C10532A0 c10532a0 = new C10532A0();
        c10532a0.m14988p("artwork");
        c10532a0.m14991t();
        c10532a0.f38442y = 4;
        String cloudId = playlistCollectionItemView.getCloudId();
        c10532a0.m14991t();
        c10532a0.f38435H = cloudId;
        String title = playlistCollectionItemView.getTitle();
        c10532a0.m14991t();
        c10532a0.f38441x = title;
        MutableLiveData<String[]> mutableLiveData = this.headerLiveImageUrls;
        c10532a0.m14991t();
        c10532a0.f38440l = mutableLiveData;
        if (this.viewModel.isHost()) {
            SpannableString expiryStringWithResetLink = getExpiryStringWithResetLink(playlistCollectionItemView);
            c10532a0.m14991t();
            c10532a0.f38436L = expiryStringWithResetLink;
        } else if (showShareLink(playlistCollectionItemView)) {
            SpannableString expiryString = getExpiryString(playlistCollectionItemView);
            c10532a0.m14991t();
            c10532a0.f38436L = expiryString;
        } else {
            c10532a0.m14991t();
            c10532a0.f38436L = null;
        }
        String collaborationInviteUrl = playlistCollectionItemView.getCollaborationInviteUrl();
        Boolean boolValueOf = Boolean.valueOf((collaborationInviteUrl == null || collaborationInviteUrl.length() == 0 || isInviteExpired(playlistCollectionItemView)) ? false : true);
        c10532a0.m14991t();
        c10532a0.f38437M = boolValueOf;
        Boolean boolValueOf2 = Boolean.valueOf(showShareLink(playlistCollectionItemView));
        c10532a0.m14991t();
        c10532a0.f38438Q = boolValueOf2;
        String imageUrl = playlistCollectionItemView.getImageUrl();
        if (imageUrl != null) {
            this.headerLiveImageUrls.setValue(new String[]{imageUrl});
        }
        C2599M c2599m = new C2599M(playlistCollectionItemView, 1, this);
        c10532a0.m14991t();
        c10532a0.f38439k = c2599m;
        add(c10532a0);
        AbstractC10469w<?> c10597v = new C10597V();
        c10597v.m14988p("header_divider");
        add(c10597v);
        ArrayList arrayList2 = collabResponse != null ? collabResponse.f76598a : null;
        C13381n1 c13381n1 = new C13381n1();
        c13381n1.m14988p("collabHeader");
        String string = this.context.getString(R.string.collaboration);
        c13381n1.m14991t();
        c13381n1.f46801l = string;
        if (this.viewModel.isHost()) {
            String string2 = this.context.getString(R.string.collaboration_end);
            c13381n1.m14991t();
            c13381n1.f46803y = string2;
        } else if (this.viewModel.isSelfProfile()) {
            String string3 = this.context.getString(R.string.collaboration_leave);
            c13381n1.m14991t();
            c13381n1.f46803y = string3;
        }
        String subtext = getSubtext(collabResponse);
        c13381n1.m14991t();
        c13381n1.f46802x = subtext;
        C2595L0 c2595l0 = new C2595L0(this);
        c13381n1.m14991t();
        c13381n1.f46800k = c2595l0;
        add(c13381n1);
        if (this.viewModel.isHost() && collabResponse != null && (arrayList = collabResponse.f76599b) != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            for (Object obj : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                final MediaEntity mediaEntity = (MediaEntity) obj;
                final C15602v0 c15602v0 = new C15602v0();
                c15602v0.m14988p(mediaEntity.getId());
                String title2 = mediaEntity.getTitle();
                c15602v0.m14991t();
                c15602v0.f52890l = title2;
                String string4 = this.context.getString(R.string.pending_collaborator_subtext);
                c15602v0.m14991t();
                c15602v0.f52891x = string4;
                Boolean bool = Boolean.TRUE;
                c15602v0.m14991t();
                c15602v0.f52882H = bool;
                Boolean boolValueOf3 = Boolean.valueOf(i10 != size + (-1));
                c15602v0.m14991t();
                c15602v0.f52884M = boolValueOf3;
                Attributes attributes = mediaEntity.getAttributes();
                if (((attributes == null || (artwork2 = attributes.getArtwork()) == null) ? null : artwork2.getUrl()) != null) {
                    String imageUrl2 = mediaEntity.getImageUrl();
                    c15602v0.m14991t();
                    c15602v0.f52892y = imageUrl2;
                }
                InterfaceC10411b0<C15602v0, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: com.apple.android.music.collection.mediaapi.fragment.T
                    @Override // com.airbnb.epoxy.InterfaceC10411b0
                    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj2, int i12) {
                        ManageCollabEpoxyController.buildModels$lambda$20$lambda$19$lambda$18$lambda$17(this.f40206a, mediaEntity, c15602v0, (C15602v0) abstractC10469w, (AbstractC10432l.a) obj2, i12);
                    }
                };
                c15602v0.m14991t();
                c15602v0.f52889k = interfaceC10411b0;
                add(c15602v0);
                i10 = i11;
            }
        }
        int size2 = arrayList2 != null ? arrayList2.size() : 0;
        if (size2 > 0) {
            AbstractC10469w<?> c10597v2 = new C10597V();
            c10597v2.m14988p("pending_header_divider");
            add(c10597v2);
        }
        if (arrayList2 != null) {
            int i12 = 0;
            for (Object obj2 : arrayList2) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                MediaEntity mediaEntity2 = (MediaEntity) obj2;
                C15602v0 c15602v1 = new C15602v0();
                c15602v1.m14988p(mediaEntity2.getId());
                c15602v1.m14991t();
                c15602v1.f52888V = i12;
                Meta meta = mediaEntity2.getMeta();
                if (C19981l.m26521c(meta != null ? meta.getRole() : null, "Host")) {
                    String string5 = this.context.getString(R.string.manage_collab_owner);
                    C19981l.m26524f(string5, "getString(...)");
                    String str = String.format(string5, Arrays.copyOf(new Object[]{mediaEntity2.getTitle()}, 1));
                    c15602v1.m14991t();
                    c15602v1.f52890l = str;
                } else {
                    String title3 = mediaEntity2.getTitle();
                    c15602v1.m14991t();
                    c15602v1.f52890l = title3;
                }
                String subtitle = ((SocialProfile) mediaEntity2).getSubtitle();
                c15602v1.m14991t();
                c15602v1.f52891x = subtitle;
                Boolean bool2 = Boolean.FALSE;
                c15602v1.m14991t();
                c15602v1.f52882H = bool2;
                String id2 = mediaEntity2.getId();
                c15602v1.m14991t();
                c15602v1.f52885Q = id2;
                Boolean boolValueOf4 = Boolean.valueOf(i12 != size2 + (-1));
                c15602v1.m14991t();
                c15602v1.f52884M = boolValueOf4;
                Attributes attributes2 = mediaEntity2.getAttributes();
                if (((attributes2 == null || (artwork = attributes2.getArtwork()) == null) ? null : artwork.getUrl()) != null) {
                    String imageUrl3 = mediaEntity2.getImageUrl();
                    c15602v1.m14991t();
                    c15602v1.f52892y = imageUrl3;
                }
                C2614P c2614p = new C2614P(this, mediaEntity2);
                c15602v1.m14991t();
                c15602v1.f52889k = c2614p;
                add(c15602v1);
                i12 = i13;
            }
        }
        if (this.viewModel.isHost()) {
            AbstractC10469w<?> c10597v3 = new C10597V();
            c10597v3.m14988p("switch_divider");
            add(c10597v3);
            C10546B0 c10546b0 = new C10546B0();
            c10546b0.m14988p("sharing_options_divider");
            String string6 = this.context.getString(R.string.sharing_options);
            c10546b0.m14991t();
            c10546b0.f38499k = string6;
            add(c10546b0);
            C12565k1 c12565k1 = new C12565k1();
            c12565k1.m14988p("approve_collab_switch");
            boolean z10 = playlistCollectionItemView.getCollaborationInviteType() == EnumC22775m.InviteOnly.m29114a();
            playlistCollectionItemView.getCollaborationInviteType();
            Boolean boolValueOf5 = Boolean.valueOf(z10);
            c12565k1.m14991t();
            c12565k1.f44823H = boolValueOf5;
            String string7 = this.context.getString(R.string.approve_collaborators);
            c12565k1.m14991t();
            c12565k1.f44828x = string7;
            if (z10) {
                ArrayList arrayList3 = collabResponse != null ? collabResponse.f76599b : null;
                if (arrayList3 == null || arrayList3.isEmpty()) {
                    String string8 = this.context.getString(R.string.manage_collab_approve_collaborators_subtext_no_pending);
                    c12565k1.m14991t();
                    c12565k1.f44829y = string8;
                } else {
                    String string9 = this.context.getString(R.string.manage_collab_approve_collaborators_subtext_with_pending);
                    c12565k1.m14991t();
                    c12565k1.f44829y = string9;
                }
            } else {
                String string10 = this.context.getString(R.string.manage_collab_approve_collaborators_subtext_unchecked);
                c12565k1.m14991t();
                c12565k1.f44829y = string10;
            }
            c12565k1.m14991t();
            c12565k1.f44824L = true;
            C2202W c2202w = new C2202W(this, 3);
            c12565k1.m14991t();
            c12565k1.f44826k = c2202w;
            C0532k c0532k = new C0532k();
            c12565k1.m14991t();
            c12565k1.f44827l = c0532k;
            add(c12565k1);
        }
    }

    public final void putBackSwipedItem(long modelId) {
        int i10 = getAdapter().f38124l;
        if (isBuildingModels()) {
            return;
        }
        C10451s adapter = getAdapter();
        for (AbstractC10469w<?> abstractC10469w : getAdapter().f38122j.f38067f) {
            if (abstractC10469w.f38181a == modelId) {
                C19981l.m26523e(abstractC10469w, "null cannot be cast to non-null type com.apple.android.music.ListItemCollabInviteeBindingModel_");
                notifyModelChanged(adapter.m14971I((C15602v0) abstractC10469w));
            }
        }
        abstractC10469w = null;
        C19981l.m26523e(abstractC10469w, "null cannot be cast to non-null type com.apple.android.music.ListItemCollabInviteeBindingModel_");
        notifyModelChanged(adapter.m14971I((C15602v0) abstractC10469w));
    }
}
