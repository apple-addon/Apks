package com.apple.android.music.mediaapi.models.anthem;

import com.apple.mediaservices.amskit.AMSException;
import dk.InterfaceC18177e;
import fk.C18551h;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001f\b\u0007\u0018\u0000 62\u00020\u0001:\u000276Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rBU\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b\u0007\u0010#R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001d\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010&R*\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\"\u0012\u0004\b*\u0010+\u001a\u0004\b'\u0010#\"\u0004\b(\u0010)R*\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010\"\u0012\u0004\b.\u0010+\u001a\u0004\b,\u0010#\"\u0004\b-\u0010)R*\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010\"\u0012\u0004\b1\u0010+\u001a\u0004\b/\u0010#\"\u0004\b0\u0010)R \u0010\u0010\u001a\u00020\u000e8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0010\u00102\u0012\u0004\b5\u0010+\u001a\u0004\b3\u00104¨\u00068"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation;", "Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "", "name", AMSException.ErrorDescription, "artRecipe", "", "isPublic", "previousPlaylistName", "previousManuallyEntered", "manuallyEntered", "generatedTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "", "seen0", "action", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getDescription", "getArtRecipe", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getPreviousPlaylistName", "setPreviousPlaylistName", "(Ljava/lang/String;)V", "getPreviousManuallyEntered", "setPreviousManuallyEntered", "(Ljava/lang/Boolean;)V", "getPreviousManuallyEntered$annotations", "()V", "getManuallyEntered", "setManuallyEntered", "getManuallyEntered$annotations", "getGeneratedTitle", "setGeneratedTitle", "getGeneratedTitle$annotations", "I", "getAction", "()I", "getAction$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class UpdateOperation extends Operation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int action;
    private final String artRecipe;
    private final String description;
    private Boolean generatedTitle;
    private final Boolean isPublic;
    private Boolean manuallyEntered;
    private final String name;
    private Boolean previousManuallyEntered;
    private String previousPlaylistName;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<UpdateOperation> serializer() {
            return UpdateOperation$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public UpdateOperation() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(UpdateOperation self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.name != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.name);
        }
        if (output.mo24452u0(serialDesc) || self.description != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.description);
        }
        if (output.mo24452u0(serialDesc) || self.artRecipe != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.artRecipe);
        }
        if (output.mo24452u0(serialDesc) || self.isPublic != null) {
            output.mo3434Z(serialDesc, 3, C18551h.f59868a, self.isPublic);
        }
        if (output.mo24452u0(serialDesc) || self.previousPlaylistName != null) {
            output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.previousPlaylistName);
        }
        output.mo3433Y(5, self.getAction(), serialDesc);
    }

    @Override // com.apple.android.music.mediaapi.models.anthem.Operation
    public int getAction() {
        return this.action;
    }

    public final String getArtRecipe() {
        return this.artRecipe;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Boolean getGeneratedTitle() {
        return this.generatedTitle;
    }

    public final Boolean getManuallyEntered() {
        return this.manuallyEntered;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getPreviousManuallyEntered() {
        return this.previousManuallyEntered;
    }

    public final String getPreviousPlaylistName() {
        return this.previousPlaylistName;
    }

    /* JADX INFO: renamed from: isPublic, reason: from getter */
    public final Boolean getIsPublic() {
        return this.isPublic;
    }

    public final void setGeneratedTitle(Boolean bool) {
        this.generatedTitle = bool;
    }

    public final void setManuallyEntered(Boolean bool) {
        this.manuallyEntered = bool;
    }

    public final void setPreviousManuallyEntered(Boolean bool) {
        this.previousManuallyEntered = bool;
    }

    public final void setPreviousPlaylistName(String str) {
        this.previousPlaylistName = str;
    }

    public /* synthetic */ UpdateOperation(int i10, String str, String str2, String str3, Boolean bool, String str4, int i11, C18558k0 c18558k0) {
        super(null);
        if ((i10 & 1) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
        if ((i10 & 2) == 0) {
            this.description = null;
        } else {
            this.description = str2;
        }
        if ((i10 & 4) == 0) {
            this.artRecipe = null;
        } else {
            this.artRecipe = str3;
        }
        if ((i10 & 8) == 0) {
            this.isPublic = null;
        } else {
            this.isPublic = bool;
        }
        if ((i10 & 16) == 0) {
            this.previousPlaylistName = null;
        } else {
            this.previousPlaylistName = str4;
        }
        Boolean bool2 = Boolean.FALSE;
        this.previousManuallyEntered = bool2;
        this.manuallyEntered = bool2;
        this.generatedTitle = bool2;
        if ((i10 & 32) == 0) {
            this.action = OperationType.RENAME_UPDATE.getActionType();
        } else {
            this.action = i11;
        }
    }

    public /* synthetic */ UpdateOperation(String str, String str2, String str3, Boolean bool, String str4, Boolean bool2, Boolean bool3, Boolean bool4, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : bool, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? Boolean.FALSE : bool2, (i10 & 64) != 0 ? Boolean.FALSE : bool3, (i10 & 128) != 0 ? Boolean.FALSE : bool4);
    }

    public UpdateOperation(String str, String str2, String str3, Boolean bool, String str4, Boolean bool2, Boolean bool3, Boolean bool4) {
        super(null);
        this.name = str;
        this.description = str2;
        this.artRecipe = str3;
        this.isPublic = bool;
        this.previousPlaylistName = str4;
        this.previousManuallyEntered = bool2;
        this.manuallyEntered = bool3;
        this.generatedTitle = bool4;
        this.action = OperationType.RENAME_UPDATE.getActionType();
    }

    public static /* synthetic */ void getAction$annotations() {
    }

    public static /* synthetic */ void getGeneratedTitle$annotations() {
    }

    public static /* synthetic */ void getManuallyEntered$annotations() {
    }

    public static /* synthetic */ void getPreviousManuallyEntered$annotations() {
    }
}
