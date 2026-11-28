package com.apple.android.music.remoteclient.generated;

import com.apple.android.music.playback.queue.LookupType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p607dh.AbstractC18156b;
import p607dh.C18155a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ContainerKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ContainerKt {
    public static final ContainerKt INSTANCE = new ContainerKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 H2\u00020\u0001:\u0002HIB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u0012H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J-\u0010\u001e\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ.\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0087\n¢\u0006\u0004\b\u001f\u0010\u001dJ0\u0010$\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u0012H\u0087\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0007¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020\t¢\u0006\u0004\b(\u0010\u000bJ\r\u0010)\u001a\u00020\f¢\u0006\u0004\b)\u0010\u000eJ\r\u0010*\u001a\u00020\t¢\u0006\u0004\b*\u0010\u000bJ\r\u0010+\u001a\u00020\f¢\u0006\u0004\b+\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R$\u00102\u001a\u00020-2\u0006\u0010\u0014\u001a\u00020-8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00108\u001a\u0002032\u0006\u0010\u0014\u001a\u0002038G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0017\u0010;\u001a\u0004\u0018\u000103*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b9\u0010:R\u001d\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00118F¢\u0006\u0006\u001a\u0004\b<\u0010=R$\u0010D\u001a\u00020?2\u0006\u0010\u0014\u001a\u00020?8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010G\u001a\u00020?2\u0006\u0010\u0014\u001a\u00020?8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010A\"\u0004\bF\u0010C¨\u0006J"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/Container$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/Container$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/Container;", "_build", "()Lcom/apple/android/music/remoteclient/generated/Container;", "", "clearContainerType", "()V", "", "hasContainerType", "()Z", "clearIdentifierSet", "hasIdentifierSet", "Ldh/a;", "Lcom/apple/android/music/remoteclient/generated/Item;", "Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl$ItemProxy;", "value", "addItem", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/Item;)V", "add", "plusAssignItem", "plusAssign", "", "values", "addAllItem", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllItem", "", "index", "setItem", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/Item;)V", "set", "clearItem", "(Ldh/a;)V", "clear", "clearPlayActivityFeatureName", "hasPlayActivityFeatureName", "clearPlayActivityQueueGroupingID", "hasPlayActivityQueueGroupingID", "Lcom/apple/android/music/remoteclient/generated/Container$Builder;", "Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;", "getContainerType", "()Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;", "setContainerType", "(Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;)V", "containerType", "Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSet;", "getIdentifierSet", "()Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSet;", "setIdentifierSet", "(Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSet;)V", "identifierSet", "getIdentifierSetOrNull", "(Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSet;", "identifierSetOrNull", "getItem", "()Ldh/a;", LookupType.ITEM, "", "getPlayActivityFeatureName", "()Ljava/lang/String;", "setPlayActivityFeatureName", "(Ljava/lang/String;)V", "playActivityFeatureName", "getPlayActivityQueueGroupingID", "setPlayActivityQueueGroupingID", "playActivityQueueGroupingID", "Companion", "ItemProxy", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Container.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/Container$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(Container.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl$ItemProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class ItemProxy extends AbstractC18156b {
            private ItemProxy() {
            }
        }

        public /* synthetic */ Dsl(Container.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ Container _build() {
            Container containerBuild = this._builder.build();
            C19981l.m26524f(containerBuild, "build(...)");
            return containerBuild;
        }

        public final /* synthetic */ void addAllItem(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllItem(values);
        }

        public final /* synthetic */ void addItem(C18155a c18155a, Item value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addItem(value);
        }

        public final void clearContainerType() {
            this._builder.clearContainerType();
        }

        public final void clearIdentifierSet() {
            this._builder.clearIdentifierSet();
        }

        public final /* synthetic */ void clearItem(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearItem();
        }

        public final void clearPlayActivityFeatureName() {
            this._builder.clearPlayActivityFeatureName();
        }

        public final void clearPlayActivityQueueGroupingID() {
            this._builder.clearPlayActivityQueueGroupingID();
        }

        public final Container.ContainerType getContainerType() {
            Container.ContainerType containerType = this._builder.getContainerType();
            C19981l.m26524f(containerType, "getContainerType(...)");
            return containerType;
        }

        public final ContainerIdentifierSet getIdentifierSet() {
            ContainerIdentifierSet identifierSet = this._builder.getIdentifierSet();
            C19981l.m26524f(identifierSet, "getIdentifierSet(...)");
            return identifierSet;
        }

        public final ContainerIdentifierSet getIdentifierSetOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return ContainerKtKt.getIdentifierSetOrNull(dsl._builder);
        }

        public final /* synthetic */ C18155a getItem() {
            List<Item> itemList = this._builder.getItemList();
            C19981l.m26524f(itemList, "getItemList(...)");
            return new C18155a(itemList);
        }

        public final String getPlayActivityFeatureName() {
            String playActivityFeatureName = this._builder.getPlayActivityFeatureName();
            C19981l.m26524f(playActivityFeatureName, "getPlayActivityFeatureName(...)");
            return playActivityFeatureName;
        }

        public final String getPlayActivityQueueGroupingID() {
            String playActivityQueueGroupingID = this._builder.getPlayActivityQueueGroupingID();
            C19981l.m26524f(playActivityQueueGroupingID, "getPlayActivityQueueGroupingID(...)");
            return playActivityQueueGroupingID;
        }

        public final boolean hasContainerType() {
            return this._builder.hasContainerType();
        }

        public final boolean hasIdentifierSet() {
            return this._builder.hasIdentifierSet();
        }

        public final boolean hasPlayActivityFeatureName() {
            return this._builder.hasPlayActivityFeatureName();
        }

        public final boolean hasPlayActivityQueueGroupingID() {
            return this._builder.hasPlayActivityQueueGroupingID();
        }

        public final /* synthetic */ void plusAssignAllItem(C18155a<Item, ItemProxy> c18155a, Iterable<Item> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllItem(c18155a, values);
        }

        public final /* synthetic */ void plusAssignItem(C18155a<Item, ItemProxy> c18155a, Item value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addItem(c18155a, value);
        }

        public final void setContainerType(Container.ContainerType value) {
            C19981l.m26525g(value, "value");
            this._builder.setContainerType(value);
        }

        public final void setIdentifierSet(ContainerIdentifierSet value) {
            C19981l.m26525g(value, "value");
            this._builder.setIdentifierSet(value);
        }

        public final /* synthetic */ void setItem(C18155a c18155a, int i10, Item value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setItem(i10, value);
        }

        public final void setPlayActivityFeatureName(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setPlayActivityFeatureName(value);
        }

        public final void setPlayActivityQueueGroupingID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setPlayActivityQueueGroupingID(value);
        }

        private Dsl(Container.Builder builder) {
            this._builder = builder;
        }
    }

    private ContainerKt() {
    }
}
