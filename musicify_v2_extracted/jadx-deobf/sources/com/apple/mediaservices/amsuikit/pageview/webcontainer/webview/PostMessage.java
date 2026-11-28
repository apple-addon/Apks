package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import android.annotation.SuppressLint;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import dk.InterfaceC18177e;
import fk.C18558k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p210Ji.C2933e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u0000 *2\u00020\u0001:\u0002+*B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bB/\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ$\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0018R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010\u001a¨\u0006,"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/PostMessage;", "", "", InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_COMMAND, "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "data", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/PostMessage;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "copy", "(Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/PostMessage;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCommand", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "getData", "getData$annotations", "()V", "Companion", "$serializer", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@SuppressLint({"UnsafeOptInUsageError"})
@InterfaceC10096h
public final /* data */ class PostMessage {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String command;
    private final StringOrObject data;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/PostMessage$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/PostMessage;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<PostMessage> serializer() {
            return PostMessage$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ PostMessage(int i10, String str, StringOrObject stringOrObject, C18558k0 c18558k0) {
        if (3 != (i10 & 3)) {
            C2933e.m4762h(i10, 3, PostMessage$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.command = str;
        this.data = stringOrObject;
    }

    public static /* synthetic */ PostMessage copy$default(PostMessage postMessage, String str, StringOrObject stringOrObject, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = postMessage.command;
        }
        if ((i10 & 2) != 0) {
            stringOrObject = postMessage.data;
        }
        return postMessage.copy(str, stringOrObject);
    }

    public static final /* synthetic */ void write$Self$AMSUIKit_release(PostMessage self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        output.mo3460w0(serialDesc, 0, self.command);
        output.mo3458v(serialDesc, 1, StringOrObjectSerializer.INSTANCE, self.data);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCommand() {
        return this.command;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StringOrObject getData() {
        return this.data;
    }

    public final PostMessage copy(String command, StringOrObject data) {
        C19981l.m26525g(command, "command");
        C19981l.m26525g(data, "data");
        return new PostMessage(command, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostMessage)) {
            return false;
        }
        PostMessage postMessage = (PostMessage) other;
        return C19981l.m26521c(this.command, postMessage.command) && C19981l.m26521c(this.data, postMessage.data);
    }

    public final String getCommand() {
        return this.command;
    }

    public final StringOrObject getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode() + (this.command.hashCode() * 31);
    }

    public String toString() {
        return "PostMessage(command=" + this.command + ", data=" + this.data + ')';
    }

    public PostMessage(String command, StringOrObject data) {
        C19981l.m26525g(command, "command");
        C19981l.m26525g(data, "data");
        this.command = command;
        this.data = data;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostMessage(String command, String data) {
        this(command, new StringOrObject.StringValue(data));
        C19981l.m26525g(command, "command");
        C19981l.m26525g(data, "data");
    }

    @InterfaceC10096h(with = StringOrObjectSerializer.class)
    public static /* synthetic */ void getData$annotations() {
    }
}
