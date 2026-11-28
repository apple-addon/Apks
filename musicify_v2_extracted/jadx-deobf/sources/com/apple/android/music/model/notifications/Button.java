package com.apple.android.music.model.notifications;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.util.PlayerConstants;
import com.google.android.gms.internal.measurement.C17167h0;
import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import fk.InterfaceC18532V;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p234L0.C3408a;
import p388Sa.C5766C;
import p449Vb.C7110O;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.AbstractC18817l;
import p660gk.C18812g;
import p660gk.C18819n;
import p660gk.C18824s;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b+\b\u0007\u0018\u0000 G2\u00020\u0001:\u0003HGIB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0014\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u007f\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0002\u0010\u0019J'\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b*\u0010&J\u000f\u0010+\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b+\u0010&J\u000f\u0010,\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b,\u0010&J\u000f\u0010-\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b-\u0010&J\u000f\u0010.\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b.\u0010&J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b3\u00104R\u001e\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\n\u00105\u0012\u0004\b6\u0010\u0003R\u001e\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\f\u00107\u0012\u0004\b8\u0010\u0003R*\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000e\u00109\u0012\u0004\b>\u0010\u0003\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u000f\u00107\u0012\u0004\b?\u0010\u0003R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0011\u0010@\u0012\u0004\bA\u0010\u0003R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0012\u00107\u0012\u0004\bB\u0010\u0003R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0013\u00107\u0012\u0004\bC\u0010\u0003R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0014\u00107\u0012\u0004\bD\u0010\u0003R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0015\u00107\u0012\u0004\bE\u0010\u0003R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0016\u00107\u0012\u0004\bF\u0010\u0003¨\u0006J"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/Button;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "seen0", "Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "type", "", "clientActionDeepLink", "Lgk/l;", "metrics", "title", "Lcom/apple/android/music/model/notifications/ServerAction;", "serverAction", "actionType", "targetType", Event.EVENT_TYPE, Event.EVENT_VERSION, "targetId", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;Ljava/lang/String;Lgk/l;Ljava/lang/String;Lcom/apple/android/music/model/notifications/ServerAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/notifications/Button;Lek/b;Ldk/e;)V", "write$Self", "getType", "()Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "getClientActionDeepLink", "()Ljava/lang/String;", "getTitle", "getServerAction", "()Lcom/apple/android/music/model/notifications/ServerAction;", "getActionType", "getTargetType", "getEventType", "getEventVersion", "getTargetId", "describeContents", "()I", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "getType$annotations", "Ljava/lang/String;", "getClientActionDeepLink$annotations", "Lgk/l;", "getMetrics", "()Lgk/l;", "setMetrics", "(Lgk/l;)V", "getMetrics$annotations", "getTitle$annotations", "Lcom/apple/android/music/model/notifications/ServerAction;", "getServerAction$annotations", "getActionType$annotations", "getTargetType$annotations", "getEventType$annotations", "getEventVersion$annotations", "getTargetId$annotations", "CREATOR", "NotificationClicksTypes", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Button implements Parcelable {
    private String actionType;
    private String clientActionDeepLink;
    private String eventType;
    private String eventVersion;
    private AbstractC18817l metrics;
    private ServerAction serverAction;
    private String targetId;
    private String targetType;
    private String title;
    private NotificationClicksTypes type;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {NotificationClicksTypes.INSTANCE.serializer(), null, null, null, null, null, null, null, null, null};

    /* JADX INFO: renamed from: com.apple.android.music.model.notifications.Button$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/Button$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/apple/android/music/model/notifications/Button;", "<init>", "()V", "Landroid/os/Parcel;", "source", "createFromParcel", "(Landroid/os/Parcel;)Lcom/apple/android/music/model/notifications/Button;", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "newArray", "(I)[Lcom/apple/android/music/model/notifications/Button;", "Lbk/c;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18532V
    public static final class Companion implements Parcelable.Creator<Button> {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<Button> serializer() {
            return Button$$serializer.INSTANCE;
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Button createFromParcel(Parcel source) {
            C19981l.m26525g(source, "source");
            return new Button(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Button[] newArray(int size) {
            return new Button[size];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "", "<init>", "(Ljava/lang/String;I)V", "TAP", "BUTTON", "OTHER", "Companion", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC10096h
    public enum NotificationClicksTypes {
        TAP,
        BUTTON,
        OTHER;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final InterfaceC8534k<InterfaceC10091c<Object>> $cachedSerializer$delegate = C8535l.m11030a(EnumC8536m.PUBLICATION, new C7110O(2));

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            private Companion() {
            }

            private final /* synthetic */ InterfaceC10091c get$cachedSerializer() {
                return (InterfaceC10091c) NotificationClicksTypes.$cachedSerializer$delegate.getValue();
            }

            public final InterfaceC10091c<NotificationClicksTypes> serializer() {
                return get$cachedSerializer();
            }

            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ InterfaceC10091c _init_$_anonymous_() {
            return C3408a.m5305j("com.apple.android.music.model.notifications.Button.NotificationClicksTypes", values(), new String[]{"tap", EnumC13331b.ACTION_CONTEXT_BUTTON, null}, new Annotation[][]{null, null, null});
        }

        public static InterfaceC18961a<NotificationClicksTypes> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ Button(int i10, NotificationClicksTypes notificationClicksTypes, String str, AbstractC18817l abstractC18817l, String str2, ServerAction serverAction, String str3, String str4, String str5, String str6, String str7, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.type = null;
        } else {
            this.type = notificationClicksTypes;
        }
        if ((i10 & 2) == 0) {
            this.clientActionDeepLink = null;
        } else {
            this.clientActionDeepLink = str;
        }
        if ((i10 & 4) == 0) {
            this.metrics = null;
        } else {
            this.metrics = abstractC18817l;
        }
        if ((i10 & 8) == 0) {
            this.title = null;
        } else {
            this.title = str2;
        }
        if ((i10 & 16) == 0) {
            this.serverAction = null;
        } else {
            this.serverAction = serverAction;
        }
        if ((i10 & 32) == 0) {
            this.actionType = null;
        } else {
            this.actionType = str3;
        }
        if ((i10 & 64) == 0) {
            this.targetType = null;
        } else {
            this.targetType = str4;
        }
        if ((i10 & 128) == 0) {
            this.eventType = null;
        } else {
            this.eventType = str5;
        }
        if ((i10 & 256) == 0) {
            this.eventVersion = null;
        } else {
            this.eventVersion = str6;
        }
        if ((i10 & 512) == 0) {
            this.targetId = null;
        } else {
            this.targetId = str7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(C18812g Json) {
        C19981l.m26525g(Json, "$this$Json");
        Json.f60472c = true;
        Json.f60473d = true;
        return Unit.f64582a;
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(Button self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.type != null) {
            output.mo3434Z(serialDesc, 0, interfaceC10091cArr[0], self.type);
        }
        if (output.mo24452u0(serialDesc) || self.clientActionDeepLink != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.clientActionDeepLink);
        }
        if (output.mo24452u0(serialDesc) || self.metrics != null) {
            output.mo3434Z(serialDesc, 2, C18819n.f60492a, self.metrics);
        }
        if (output.mo24452u0(serialDesc) || self.title != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.title);
        }
        if (output.mo24452u0(serialDesc) || self.serverAction != null) {
            output.mo3434Z(serialDesc, 4, ServerAction$$serializer.INSTANCE, self.serverAction);
        }
        if (output.mo24452u0(serialDesc) || self.actionType != null) {
            output.mo3434Z(serialDesc, 5, C18566o0.f59891a, self.actionType);
        }
        if (output.mo24452u0(serialDesc) || self.targetType != null) {
            output.mo3434Z(serialDesc, 6, C18566o0.f59891a, self.targetType);
        }
        if (output.mo24452u0(serialDesc) || self.eventType != null) {
            output.mo3434Z(serialDesc, 7, C18566o0.f59891a, self.eventType);
        }
        if (output.mo24452u0(serialDesc) || self.eventVersion != null) {
            output.mo3434Z(serialDesc, 8, C18566o0.f59891a, self.eventVersion);
        }
        if (!output.mo24452u0(serialDesc) && self.targetId == null) {
            return;
        }
        output.mo3434Z(serialDesc, 9, C18566o0.f59891a, self.targetId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getClientActionDeepLink() {
        return this.clientActionDeepLink;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getEventVersion() {
        return this.eventVersion;
    }

    public final AbstractC18817l getMetrics() {
        return this.metrics;
    }

    public final ServerAction getServerAction() {
        return this.serverAction;
    }

    public final String getTargetId() {
        return this.targetId;
    }

    public final String getTargetType() {
        return this.targetType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final NotificationClicksTypes getType() {
        NotificationClicksTypes notificationClicksTypes = this.type;
        return notificationClicksTypes == null ? NotificationClicksTypes.OTHER : notificationClicksTypes;
    }

    public final void setMetrics(AbstractC18817l abstractC18817l) {
        this.metrics = abstractC18817l;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        C19981l.m26525g(dest, "dest");
        NotificationClicksTypes notificationClicksTypes = this.type;
        dest.writeInt(notificationClicksTypes != null ? notificationClicksTypes.ordinal() : -1);
        dest.writeString(this.clientActionDeepLink);
        AbstractC18817l abstractC18817l = this.metrics;
        dest.writeString(abstractC18817l != null ? abstractC18817l.toString() : null);
        dest.writeString(this.title);
        dest.writeSerializable(this.serverAction);
        dest.writeString(this.actionType);
        dest.writeString(this.targetType);
        dest.writeString(this.eventType);
        dest.writeString(this.eventVersion);
        dest.writeString(this.targetId);
    }

    public Button() {
    }

    public Button(Parcel parcel) {
        C19981l.m26525g(parcel, "parcel");
        int i10 = parcel.readInt();
        this.type = i10 == -1 ? null : NotificationClicksTypes.values()[i10];
        this.clientActionDeepLink = parcel.readString();
        String string = parcel.readString();
        if (string != null) {
            try {
                this.metrics = C18824s.m25077a(new C5766C(3)).m25054e(string);
            } catch (Exception e10) {
                e10.toString();
                this.metrics = null;
            }
        }
        this.title = parcel.readString();
        Serializable serializable = parcel.readSerializable();
        this.serverAction = serializable instanceof ServerAction ? (ServerAction) serializable : null;
        this.actionType = parcel.readString();
        this.targetType = parcel.readString();
        this.eventType = parcel.readString();
        this.eventVersion = parcel.readString();
        this.targetId = parcel.readString();
    }

    private static /* synthetic */ void getActionType$annotations() {
    }

    private static /* synthetic */ void getClientActionDeepLink$annotations() {
    }

    private static /* synthetic */ void getEventType$annotations() {
    }

    private static /* synthetic */ void getEventVersion$annotations() {
    }

    public static /* synthetic */ void getMetrics$annotations() {
    }

    private static /* synthetic */ void getServerAction$annotations() {
    }

    private static /* synthetic */ void getTargetId$annotations() {
    }

    private static /* synthetic */ void getTargetType$annotations() {
    }

    private static /* synthetic */ void getTitle$annotations() {
    }

    private static /* synthetic */ void getType$annotations() {
    }
}
