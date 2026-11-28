package com.apple.android.music.model.notifications;

import Sa.C;
import Vb.O;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.metrics.b;
import com.apple.android.music.playback.util.PlayerConstants;
import com.google.android.gms.internal.measurement.C4609h0;
import fk.V;
import fk.k0;
import fk.o0;
import gk.g;
import gk.l;
import gk.n;
import gk.s;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;
import p020ai.k;
import p020ai.m;
import p044bk.c;
import p044bk.h;
import p088dk.e;
import p169hi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b+\b\u0007\u0018\u0000 G2\u00020\u0001:\u0003HGIB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0014\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u007f\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0002\u0010\u0019J'\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b*\u0010&J\u000f\u0010+\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b+\u0010&J\u000f\u0010,\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b,\u0010&J\u000f\u0010-\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b-\u0010&J\u000f\u0010.\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b.\u0010&J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b3\u00104R\u001e\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\n\u00105\u0012\u0004\b6\u0010\u0003R\u001e\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\f\u00107\u0012\u0004\b8\u0010\u0003R*\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000e\u00109\u0012\u0004\b>\u0010\u0003\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u000f\u00107\u0012\u0004\b?\u0010\u0003R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0011\u0010@\u0012\u0004\bA\u0010\u0003R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0012\u00107\u0012\u0004\bB\u0010\u0003R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0013\u00107\u0012\u0004\bC\u0010\u0003R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0014\u00107\u0012\u0004\bD\u0010\u0003R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0015\u00107\u0012\u0004\bE\u0010\u0003R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0016\u00107\u0012\u0004\bF\u0010\u0003¨\u0006J"}, d2 = {"Lcom/apple/android/music/model/notifications/Button;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "seen0", "Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "type", "", "clientActionDeepLink", "Lgk/l;", "metrics", "title", "Lcom/apple/android/music/model/notifications/ServerAction;", "serverAction", "actionType", "targetType", Event.EVENT_TYPE, Event.EVENT_VERSION, "targetId", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;Ljava/lang/String;Lgk/l;Ljava/lang/String;Lcom/apple/android/music/model/notifications/ServerAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/notifications/Button;Lek/b;Ldk/e;)V", "write$Self", "getType", "()Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "getClientActionDeepLink", "()Ljava/lang/String;", "getTitle", "getServerAction", "()Lcom/apple/android/music/model/notifications/ServerAction;", "getActionType", "getTargetType", "getEventType", "getEventVersion", "getTargetId", "describeContents", "()I", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "getType$annotations", "Ljava/lang/String;", "getClientActionDeepLink$annotations", "Lgk/l;", "getMetrics", "()Lgk/l;", "setMetrics", "(Lgk/l;)V", "getMetrics$annotations", "getTitle$annotations", "Lcom/apple/android/music/model/notifications/ServerAction;", "getServerAction$annotations", "getActionType$annotations", "getTargetType$annotations", "getEventType$annotations", "getEventVersion$annotations", "getTargetId$annotations", "CREATOR", "NotificationClicksTypes", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class Button implements Parcelable {
    private String actionType;
    private String clientActionDeepLink;
    private String eventType;
    private String eventVersion;
    private l metrics;
    private ServerAction serverAction;
    private String targetId;
    private String targetType;
    private String title;
    private NotificationClicksTypes type;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final c<Object>[] $childSerializers = {NotificationClicksTypes.INSTANCE.serializer(), null, null, null, null, null, null, null, null, null};

    /* JADX INFO: renamed from: com.apple.android.music.model.notifications.Button$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/model/notifications/Button$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/apple/android/music/model/notifications/Button;", "<init>", "()V", "Landroid/os/Parcel;", "source", "createFromParcel", "(Landroid/os/Parcel;)Lcom/apple/android/music/model/notifications/Button;", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "newArray", "(I)[Lcom/apple/android/music/model/notifications/Button;", "Lbk/c;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @V
    public static final class Companion implements Parcelable.Creator<Button> {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final c<Button> serializer() {
            return Button$$serializer.INSTANCE;
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Button createFromParcel(Parcel source) {
            kotlin.jvm.internal.l.g(source, "source");
            return new Button(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Button[] newArray(int size) {
            return new Button[size];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "", "<init>", "(Ljava/lang/String;I)V", "TAP", "BUTTON", "OTHER", "Companion", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @h
    public enum NotificationClicksTypes {
        TAP,
        BUTTON,
        OTHER;

        private static final /* synthetic */ a $ENTRIES = C4609h0.e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final k<c<Object>> $cachedSerializer$delegate = p020ai.l.a(m.PUBLICATION, new O(2));

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            private final /* synthetic */ c get$cachedSerializer() {
                return (c) NotificationClicksTypes.$cachedSerializer$delegate.getValue();
            }

            public final c<NotificationClicksTypes> serializer() {
                return get$cachedSerializer();
            }

            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ c _init_$_anonymous_() {
            return L0.a.j("com.apple.android.music.model.notifications.Button.NotificationClicksTypes", values(), new String[]{"tap", b.ACTION_CONTEXT_BUTTON, null}, new Annotation[][]{null, null, null});
        }

        public static a<NotificationClicksTypes> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ Button(int i10, NotificationClicksTypes notificationClicksTypes, String str, l lVar, String str2, ServerAction serverAction, String str3, String str4, String str5, String str6, String str7, k0 k0Var) {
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
            this.metrics = lVar;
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
    public static final Unit _init_$lambda$0(g Json) {
        kotlin.jvm.internal.l.g(Json, "$this$Json");
        Json.f58912c = true;
        Json.f58913d = true;
        return Unit.f62964a;
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(Button self, ek.b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || self.type != null) {
            output.Z(serialDesc, 0, cVarArr[0], self.type);
        }
        if (output.u0(serialDesc) || self.clientActionDeepLink != null) {
            output.Z(serialDesc, 1, o0.f58340a, self.clientActionDeepLink);
        }
        if (output.u0(serialDesc) || self.metrics != null) {
            output.Z(serialDesc, 2, n.f58932a, self.metrics);
        }
        if (output.u0(serialDesc) || self.title != null) {
            output.Z(serialDesc, 3, o0.f58340a, self.title);
        }
        if (output.u0(serialDesc) || self.serverAction != null) {
            output.Z(serialDesc, 4, ServerAction$$serializer.INSTANCE, self.serverAction);
        }
        if (output.u0(serialDesc) || self.actionType != null) {
            output.Z(serialDesc, 5, o0.f58340a, self.actionType);
        }
        if (output.u0(serialDesc) || self.targetType != null) {
            output.Z(serialDesc, 6, o0.f58340a, self.targetType);
        }
        if (output.u0(serialDesc) || self.eventType != null) {
            output.Z(serialDesc, 7, o0.f58340a, self.eventType);
        }
        if (output.u0(serialDesc) || self.eventVersion != null) {
            output.Z(serialDesc, 8, o0.f58340a, self.eventVersion);
        }
        if (!output.u0(serialDesc) && self.targetId == null) {
            return;
        }
        output.Z(serialDesc, 9, o0.f58340a, self.targetId);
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

    public final l getMetrics() {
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

    public final void setMetrics(l lVar) {
        this.metrics = lVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        kotlin.jvm.internal.l.g(dest, "dest");
        NotificationClicksTypes notificationClicksTypes = this.type;
        dest.writeInt(notificationClicksTypes != null ? notificationClicksTypes.ordinal() : -1);
        dest.writeString(this.clientActionDeepLink);
        l lVar = this.metrics;
        dest.writeString(lVar != null ? lVar.toString() : null);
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
        kotlin.jvm.internal.l.g(parcel, "parcel");
        int i10 = parcel.readInt();
        this.type = i10 == -1 ? null : NotificationClicksTypes.values()[i10];
        this.clientActionDeepLink = parcel.readString();
        String string = parcel.readString();
        if (string != null) {
            try {
                this.metrics = s.a(new C(3)).e(string);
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
