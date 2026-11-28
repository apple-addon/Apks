package com.apple.android.music.model;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/apple/android/music/model/ContentTypeAware;", "", "getContentType", "", "isFolder", "", "isSmart", "isSmartGenius", "Companion", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ContentTypeAware {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u007f\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0010JQ\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/model/ContentTypeAware$Companion;", "", "<init>", "()V", "T", "", "type", "Lkotlin/Function0;", "artistAction", "connectPostAction", "localNewPlaylistAction", "videoAction", "movieAction", "socialProfileAction", "defaultAction", "executeByContentType", "(ILoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;", "Lcom/apple/android/music/model/ContentTypeAware;", "folderAction", "smartAction", "geniusAction", "executeByPlaylistType", "(Lcom/apple/android/music/model/ContentTypeAware;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final <T> T executeByContentType(int type, a<? extends T> artistAction, a<? extends T> connectPostAction, a<? extends T> localNewPlaylistAction, a<? extends T> videoAction, a<? extends T> movieAction, a<? extends T> socialProfileAction, a<? extends T> defaultAction) {
            l.g(artistAction, "artistAction");
            l.g(connectPostAction, "connectPostAction");
            l.g(localNewPlaylistAction, "localNewPlaylistAction");
            l.g(videoAction, "videoAction");
            l.g(movieAction, "movieAction");
            l.g(socialProfileAction, "socialProfileAction");
            l.g(defaultAction, "defaultAction");
            if (type != 2) {
                if (type == 6) {
                    return artistAction.invoke();
                }
                if (type != 14) {
                    if (type == 24) {
                        return connectPostAction.invoke();
                    }
                    if (type == 30) {
                        return movieAction.invoke();
                    }
                    if (type != 33) {
                        if (type == 37) {
                            return socialProfileAction.invoke();
                        }
                        if (type == 43) {
                            return localNewPlaylistAction.invoke();
                        }
                        if (type != 26 && type != 27) {
                            return defaultAction.invoke();
                        }
                    }
                }
            }
            return videoAction.invoke();
        }

        public final <T> T executeByPlaylistType(ContentTypeAware contentTypeAware, a<? extends T> folderAction, a<? extends T> smartAction, a<? extends T> geniusAction, a<? extends T> defaultAction) {
            l.g(contentTypeAware, "<this>");
            l.g(folderAction, "folderAction");
            l.g(smartAction, "smartAction");
            l.g(geniusAction, "geniusAction");
            l.g(defaultAction, "defaultAction");
            if (contentTypeAware.isFolder()) {
                return folderAction.invoke();
            }
            if (contentTypeAware.isSmart()) {
                return smartAction.invoke();
            }
            return contentTypeAware.isSmartGenius() ? geniusAction.invoke() : defaultAction.invoke();
        }
    }

    static <T> T executeByContentType(int i10, a<? extends T> aVar, a<? extends T> aVar2, a<? extends T> aVar3, a<? extends T> aVar4, a<? extends T> aVar5, a<? extends T> aVar6, a<? extends T> aVar7) {
        return (T) INSTANCE.executeByContentType(i10, aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    static <T> T executeByPlaylistType(ContentTypeAware contentTypeAware, a<? extends T> aVar, a<? extends T> aVar2, a<? extends T> aVar3, a<? extends T> aVar4) {
        return (T) INSTANCE.executeByPlaylistType(contentTypeAware, aVar, aVar2, aVar3, aVar4);
    }

    int getContentType();

    boolean isFolder();

    boolean isSmart();

    boolean isSmartGenius();
}
