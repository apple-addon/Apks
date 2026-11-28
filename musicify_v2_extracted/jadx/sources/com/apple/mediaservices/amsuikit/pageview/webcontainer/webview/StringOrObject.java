package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import H.C1151a;
import Ji.e;
import Rb.C1877f;
import android.annotation.SuppressLint;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import ek.b;
import fk.k0;
import gk.A;
import gk.y;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import p020ai.k;
import p020ai.l;
import p020ai.m;
import p044bk.c;
import p044bk.g;
import p044bk.h;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00112\u00020\u0001:\u0003\u0012\u0013\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "", "<init>", "()V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;Lek/b;Ldk/e;)V", "Companion", "StringValue", "ObjectValue", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public abstract class StringOrObject {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final k<c<Object>> $cachedSerializer$delegate = l.a(m.PUBLICATION, new C1877f(4));

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ c get$cachedSerializer() {
            return (c) StringOrObject.$cachedSerializer$delegate.getValue();
        }

        public final c<StringOrObject> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0015¨\u0006&"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "Lgk/y;", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "<init>", "(Lgk/y;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILgk/y;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Lgk/y;", "copy", "(Lgk/y;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lgk/y;", "getContent", "Companion", "$serializer", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SuppressLint({"UnsafeOptInUsageError"})
    @h
    public static final /* data */ class ObjectValue extends StringOrObject {
        private final y content;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final c<ObjectValue> serializer() {
                return StringOrObject$ObjectValue$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ObjectValue(int i10, y yVar, k0 k0Var) {
            super(i10, k0Var);
            if (1 != (i10 & 1)) {
                e.h(i10, 1, StringOrObject$ObjectValue$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.content = yVar;
        }

        public static /* synthetic */ ObjectValue copy$default(ObjectValue objectValue, y yVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                yVar = objectValue.content;
            }
            return objectValue.copy(yVar);
        }

        public static final /* synthetic */ void write$Self$AMSUIKit_release(ObjectValue self, b output, p088dk.e serialDesc) {
            StringOrObject.write$Self(self, output, serialDesc);
            output.v(serialDesc, 0, A.f58892a, self.content);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final y getContent() {
            return this.content;
        }

        public final ObjectValue copy(y content) {
            kotlin.jvm.internal.l.g(content, "content");
            return new ObjectValue(content);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ObjectValue) && kotlin.jvm.internal.l.c(this.content, ((ObjectValue) other).content);
        }

        public final y getContent() {
            return this.content;
        }

        public int hashCode() {
            return this.content.f58943a.hashCode();
        }

        public String toString() {
            return "ObjectValue(content=" + this.content + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ObjectValue(y content) {
            super(null);
            kotlin.jvm.internal.l.g(content, "content");
            this.content = content;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getContent", "Companion", "$serializer", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SuppressLint({"UnsafeOptInUsageError"})
    @h
    public static final /* data */ class StringValue extends StringOrObject {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String content;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final c<StringValue> serializer() {
                return StringOrObject$StringValue$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ StringValue(int i10, String str, k0 k0Var) {
            super(i10, k0Var);
            if (1 != (i10 & 1)) {
                e.h(i10, 1, StringOrObject$StringValue$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.content = str;
        }

        public static /* synthetic */ StringValue copy$default(StringValue stringValue, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = stringValue.content;
            }
            return stringValue.copy(str);
        }

        public static final /* synthetic */ void write$Self$AMSUIKit_release(StringValue self, b output, p088dk.e serialDesc) {
            StringOrObject.write$Self(self, output, serialDesc);
            output.w0(serialDesc, 0, self.content);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        public final StringValue copy(String content) {
            kotlin.jvm.internal.l.g(content, "content");
            return new StringValue(content);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StringValue) && kotlin.jvm.internal.l.c(this.content, ((StringValue) other).content);
        }

        public final String getContent() {
            return this.content;
        }

        public int hashCode() {
            return this.content.hashCode();
        }

        public String toString() {
            return C1151a.f(new StringBuilder("StringValue(content="), this.content, ')');
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StringValue(String content) {
            super(null);
            kotlin.jvm.internal.l.g(content, "content");
            this.content = content;
        }
    }

    public /* synthetic */ StringOrObject(C5263g c5263g) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c _init_$_anonymous_() {
        H h3 = G.f62970a;
        return new g(h3.b(StringOrObject.class), new d[]{h3.b(ObjectValue.class), h3.b(StringValue.class)}, new c[]{StringOrObject$ObjectValue$$serializer.INSTANCE, StringOrObject$StringValue$$serializer.INSTANCE}, new Annotation[0]);
    }

    private StringOrObject() {
    }

    public /* synthetic */ StringOrObject(int i10, k0 k0Var) {
    }

    public static final /* synthetic */ void write$Self(StringOrObject self, b output, p088dk.e serialDesc) {
    }
}
