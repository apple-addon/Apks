package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.google.firebase.messaging.Constants;
import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002%&B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b\"\u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b#\u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b$\u0010!¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Link;", "Ljava/io/Serializable;", "", "url", InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TARGET, "feature", Constants.ScionAnalytics.PARAM_LABEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/Link;Lek/b;Ldk/e;)V", "write$Self", "Landroid/os/Bundle;", "extras", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "toMediaEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "getTarget", "getFeature", "getLabel", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Link implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String FEATURE_EXTERNAL = "external";
    public static final String FEATURE_REPLAY = "replay";
    public static final String TARGET_EXTERNAL = "external";
    private final String feature;
    private final String label;
    private final String target;
    private final String url;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Link$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Link;", "serializer", "()Lbk/c;", "", "TARGET_EXTERNAL", "Ljava/lang/String;", "FEATURE_REPLAY", "FEATURE_EXTERNAL", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<Link> serializer() {
            return Link$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public Link() {
        this((String) null, (String) null, (String) null, (String) null, 15, (C19976g) null);
    }

    public static /* synthetic */ CollectionItemView toCollectionItemView$default(Link link, Bundle bundle, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bundle = null;
        }
        return link.toCollectionItemView(bundle);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Link self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.url != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.url);
        }
        if (output.mo24452u0(serialDesc) || self.target != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.target);
        }
        if (output.mo24452u0(serialDesc) || self.feature != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.feature);
        }
        if (!output.mo24452u0(serialDesc) && self.label == null) {
            return;
        }
        output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.label);
    }

    public final String getFeature() {
        return this.feature;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getTarget() {
        return this.target;
    }

    public final String getUrl() {
        return this.url;
    }

    public final CollectionItemView toCollectionItemView(Bundle extras) {
        com.apple.android.music.model.Link link = new com.apple.android.music.model.Link();
        link.setTitle(this.label);
        link.setExternal(C19981l.m26521c(this.target, "external"));
        link.setUrl(this.url);
        link.setFeature(this.feature);
        return link;
    }

    public final MediaEntity toMediaEntity() {
        return new LinkMediaEntity(this);
    }

    public /* synthetic */ Link(int i10, String str, String str2, String str3, String str4, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.url = null;
        } else {
            this.url = str;
        }
        if ((i10 & 2) == 0) {
            this.target = null;
        } else {
            this.target = str2;
        }
        if ((i10 & 4) == 0) {
            this.feature = null;
        } else {
            this.feature = str3;
        }
        if ((i10 & 8) == 0) {
            this.label = null;
        } else {
            this.label = str4;
        }
    }

    public Link(String str, String str2, String str3, String str4) {
        this.url = str;
        this.target = str2;
        this.feature = str3;
        this.label = str4;
    }

    public /* synthetic */ Link(String str, String str2, String str3, String str4, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }
}
