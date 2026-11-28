package com.apple.android.music.groupings;

import X8.n0;
import X8.o0;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Grouping;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p042bi.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0516a f43278a = new C0516a();

    /* JADX INFO: renamed from: com.apple.android.music.groupings.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0516a {
        /* JADX WARN: Code duplicated, block: B:33:0x006d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:34:0x006f  */
        /* JADX WARN: Code duplicated, block: B:36:0x007b  */
        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
        /* JADX WARN: Code duplicated, block: B:40:0x008a  */
        /* JADX WARN: Multi-variable type inference failed */
        public static void a(MediaEntity mediaEntity, n0 filter, MutableLiveData resultNotifier, MutableLiveData mutableLiveData, String tabName, String pageName) {
            String str;
            String url;
            Attributes attributes;
            String name;
            MediaEntity[] entities;
            MediaEntity mediaEntity2;
            Map<String, Relationship> relationships;
            MediaEntity[] entities2;
            o0 o0Var;
            o0 o0Var2;
            o0 o0Var3;
            l.g(filter, "filter");
            l.g(resultNotifier, "resultNotifier");
            l.g(tabName, "tabName");
            l.g(pageName, "pageName");
            if (mediaEntity != null) {
                if (l.c(mediaEntity.getId(), (mutableLiveData == null || (o0Var3 = (o0) mutableLiveData.getValue()) == null) ? null : o0Var3.f26070a)) {
                    String url2 = mediaEntity.getUrl();
                    if (url2 == null) {
                        url2 = mediaEntity.getHref();
                    }
                    if (l.c(url2, (mutableLiveData == null || (o0Var2 = (o0) mutableLiveData.getValue()) == null) ? null : o0Var2.f26071b)) {
                        Attributes attributes2 = mediaEntity.getAttributes();
                        if (!l.c(attributes2 != null ? attributes2.getName() : null, (mutableLiveData == null || (o0Var = (o0) mutableLiveData.getValue()) == null) ? null : o0Var.f26072c)) {
                            if (mutableLiveData != null) {
                                String id2 = mediaEntity.getId();
                                url = mediaEntity.getUrl();
                                if (url == null) {
                                    url = mediaEntity.getHref();
                                }
                                attributes = mediaEntity.getAttributes();
                                if (attributes != null) {
                                    name = attributes.getName();
                                } else {
                                    name = null;
                                }
                                mutableLiveData.postValue(new o0(id2, url, name));
                            }
                        }
                    } else if (mutableLiveData != null) {
                        String id3 = mediaEntity.getId();
                        url = mediaEntity.getUrl();
                        if (url == null) {
                            url = mediaEntity.getHref();
                        }
                        attributes = mediaEntity.getAttributes();
                        if (attributes != null) {
                            name = attributes.getName();
                        } else {
                            name = null;
                        }
                        mutableLiveData.postValue(new o0(id3, url, name));
                    }
                } else if (mutableLiveData != null) {
                    String id4 = mediaEntity.getId();
                    url = mediaEntity.getUrl();
                    if (url == null) {
                        url = mediaEntity.getHref();
                    }
                    attributes = mediaEntity.getAttributes();
                    if (attributes != null) {
                        name = attributes.getName();
                    } else {
                        name = null;
                    }
                    mutableLiveData.postValue(new o0(id4, url, name));
                }
                Map<String, Relationship> relationships2 = mediaEntity.getRelationships();
                if (relationships2 != null) {
                    Relationship relationship = relationships2.get(Grouping.Relationship.TABS);
                    if (relationship == null || (entities = relationship.getEntities()) == null || (mediaEntity2 = (MediaEntity) n.S(entities)) == null || (relationships = mediaEntity2.getRelationships()) == null) {
                        C0516a c0516a = a.f43278a;
                        str = "No relationships found in the (" + tabName + ") tab. Server response: " + relationships2;
                    } else {
                        Relationship relationship2 = relationships.get("children");
                        if (relationship2 == null || (entities2 = relationship2.getEntities()) == null) {
                            C0516a c0516a2 = a.f43278a;
                            str = "No child EditorialElements found in the (" + tabName + ") tab. Server response: " + relationships;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            filter.a(entities2);
                            for (MediaEntity mediaEntity3 : entities2) {
                                if (mediaEntity3 instanceof EditorialElement) {
                                    EditorialElement editorialElement = (EditorialElement) mediaEntity3;
                                    String kind = editorialElement.getKind();
                                    if (kind == null) {
                                        C0516a c0516a3 = a.f43278a;
                                        editorialElement.getKind();
                                    } else if (!filter.isValidFcKind(Integer.parseInt(kind))) {
                                        C0516a c0516a4 = a.f43278a;
                                    } else if (editorialElement.shouldExclude()) {
                                        C0516a c0516a5 = a.f43278a;
                                    } else {
                                        arrayList.add(mediaEntity3);
                                    }
                                } else {
                                    C0516a c0516a6 = a.f43278a;
                                    G.f62970a.b(EditorialElement.class).i();
                                    Objects.toString(mediaEntity3);
                                }
                            }
                            C0516a c0516a7 = a.f43278a;
                            arrayList.size();
                            resultNotifier.postValue(new T0(U0.SUCCESS, arrayList, null));
                            str = null;
                        }
                    }
                } else {
                    C0516a c0516a8 = a.f43278a;
                    str = "No relationships found in " + pageName + " - Main grouping. Server response: " + mediaEntity;
                }
            } else {
                str = "No root grouping found in " + pageName + " response. Server response: " + mediaEntity;
            }
            if (str != null) {
                Exception exc = new Exception(str);
                C0516a c0516a9 = a.f43278a;
                exc.getMessage();
                resultNotifier.postValue(new T0(U0.FAIL, null, exc));
            }
        }

        public static /* synthetic */ void b(C0516a c0516a, MediaEntity mediaEntity, n0 n0Var, MutableLiveData mutableLiveData, MutableLiveData mutableLiveData2, int i10) {
            String str = (i10 & 32) != 0 ? "the" : "Grouping";
            c0516a.getClass();
            a(mediaEntity, n0Var, mutableLiveData, mutableLiveData2, "", str);
        }
    }
}
